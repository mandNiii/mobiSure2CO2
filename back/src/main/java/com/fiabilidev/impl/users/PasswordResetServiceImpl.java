package com.fiabilidev.impl.users;

import com.fiabilidev.domain.users.AppUser;
import com.fiabilidev.repository.users.AppUserRepository;
import com.fiabilidev.service.email.EmailSenderService;
import com.fiabilidev.service.users.PasswordResetService;
import com.fiabilidev.utils.GenerateTempPasswordUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.mail.MailSendException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class PasswordResetServiceImpl implements PasswordResetService {

    private static final Logger logger = LoggerFactory.getLogger(PasswordResetServiceImpl.class);

    private final AppUserRepository appUserRepository;

    private final BCryptPasswordEncoder bCryptPasswordEncoder;

    private final EmailSenderService emailSenderService;

    public PasswordResetServiceImpl(AppUserRepository appUserRepository, BCryptPasswordEncoder bCryptPasswordEncoder,
                                    EmailSenderService emailSenderService) {
        this.appUserRepository = appUserRepository;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
        this.emailSenderService = emailSenderService;
    }

    @Override
    public void resetPassword(String userEmail) {
        AppUser user = appUserRepository.findAppUserByEmail(userEmail);
        if (user == null) {
            logger.warn("A reset password request was made for a non-existing user with email: {}", userEmail);
            return;
        }
        try {
            // we do not return any type of error if the user does not exist to avoid information leak
            String temporaryPassword = GenerateTempPasswordUtil.generateRandomPassword();
            emailSenderService.sendTemporaryPasswordEmail(user.getEmail(), temporaryPassword);
            user.setPassword(bCryptPasswordEncoder.encode(temporaryPassword));
            user.setHasToChangePassword(true);
            appUserRepository.save(user);
        } catch (MailSendException e) {
            logger.error("An error occurred while sending the temporary password email to user with email: {}",
                    userEmail);
        }
    }
}
