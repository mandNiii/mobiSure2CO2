package com.fiabilidev.mapper;

import com.fiabilidev.domain.contracts.Assistance;
import com.fiabilidev.domain.contracts.AssistanceFile;
import com.fiabilidev.domain.contracts.AvailableOption;
import com.fiabilidev.domain.contracts.Contract;
import com.fiabilidev.domain.contracts.ContractOption;
import com.fiabilidev.domain.contracts.ContractTemplate;
import com.fiabilidev.domain.users.AppAdmin;
import com.fiabilidev.domain.users.AppClient;
import com.fiabilidev.domain.users.AppEnterprise;
import com.fiabilidev.domain.users.AppInternalUser;
import com.fiabilidev.domain.users.AppUser;
import com.fiabilidev.domain.notifications.Notification;
import com.fiabilidev.dto.contracts.AssistanceDTO;
import com.fiabilidev.dto.contracts.AssistanceFileDTO;
import com.fiabilidev.dto.contracts.AvailableOptionDTO;
import com.fiabilidev.dto.contracts.ContractDTO;
import com.fiabilidev.dto.contracts.ContractOptionDTO;
import com.fiabilidev.dto.contracts.ContractTemplateDTO;
import com.fiabilidev.dto.users.AppAdminDTO;
import com.fiabilidev.dto.users.AppClientDTO;
import com.fiabilidev.dto.users.AppEnterpriseDTO;
import com.fiabilidev.dto.users.AppInternalUserDTO;
import com.fiabilidev.dto.users.AppUserDTO;
import com.fiabilidev.dto.notifications.NotificationDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;
import java.util.Set;

@Mapper(componentModel = "spring")
public interface DtoMapper {

    //AppUser
    AppUserDTO toAppUserDTO(AppUser appUser);

    AppUser toAppUser(AppUserDTO appUserDTO);

    List<AppUserDTO> toAppUsersDTOS(List<AppUser> appUsers);

    List<AppUser> toAppUsers(List<AppUserDTO> appUserDTOList);

    //AppClient
    @Mapping(target = "contracts", source = "contracts")
    AppClientDTO toAppClientDTO(AppClient appClient);

    @Mapping(target = "contracts", ignore = true)
    AppClient toAppClient(AppClientDTO appClientDTO);

    List<AppClientDTO> toAppClientDTOS(List<AppClient> appClient);

    List<AppClient> toAppClients(List<AppClientDTO> appClientDTO);

    //AppInternalUser
    AppInternalUserDTO toAppInternalUserDTO(AppInternalUser appInternalUser);

    AppInternalUser toAppInternalUser(AppInternalUserDTO appInternalUserDTO);

    //AppAdmin
    AppAdminDTO toAppAdminDTO(AppAdmin appAdmin);

    AppAdmin toAppAdmin(AppAdminDTO appAdminDTO);

    //Notification
    Notification toNotification(NotificationDTO notificationDTO);

    NotificationDTO toNotificationDTO(Notification notification);

    AppEnterpriseDTO toAppEnterpriseDTO(AppEnterprise appEnterprise);

    AppEnterprise toAppEnterprise(AppEnterpriseDTO appEnterpriseDTO);

    // Contract
    @Mapping(target = "clientId", source = "client.id")
    @Mapping(target = "assistances", source = "assistances")
    @Mapping(target = "status", source = "status")
    @Mapping(target = "transportationType", source = "transportationType")
    @Mapping(target = "options", source = "options")
    @Mapping(target = "carbonOffsetting", source = "carbonOffsetting")
    ContractDTO toContractDTO(Contract contract);

    @Mapping(target = "client", ignore = true)
    Contract toContract(ContractDTO contractDTO);

    ContractTemplateDTO toContractTemplateDTO(ContractTemplate contractTemplate);
    ContractTemplate toContractTemplate(ContractTemplateDTO contractTemplateDTO);
    List<ContractTemplateDTO> toContractTemplateDTOs(List<ContractTemplate> contractTemplates);
    List<ContractTemplate> toContractTemplates(List<ContractTemplateDTO> contractTemplateDTOs);

    AvailableOptionDTO toAvailableOptionDTO(AvailableOption availableOption);
    AvailableOption toAvailableOption(AvailableOptionDTO availableOptionDTO);
    List<AvailableOptionDTO> toAvailableOptionDTOList(Set<AvailableOption> availableOptions);
    Set<AvailableOption> toAvailableOptionSet(List<AvailableOptionDTO> availableOptionDTOs);


    @Mapping(source = "contract.referenceNumber", target = "contractReferenceNumber")
    @Mapping(source = "file.id", target = "assistanceFileId")
    AssistanceDTO toAssistanceDTO(Assistance assistance);

    @Mapping(target = "contract", ignore = true)
    @Mapping(target = "file", ignore = true)
    @Mapping(target = "employee", ignore = true)
    Assistance toAssistance(AssistanceDTO assistanceDTO);
    Set<AssistanceDTO> toAssistanceDTOSet(Set<Assistance> assistances);
    Set<Assistance> toAssistanceSet(Set<AssistanceDTO> assistanceDTOs);

    @Mapping(source = "assistance.id", target = "assistanceId")
    @Mapping(source = "employee.id", target = "employeeId")
    AssistanceFileDTO toAssistanceFileDTO(AssistanceFile assistanceFile);

    @Mapping(target = "assistance", ignore = true)
    @Mapping(target = "employee", ignore = true)
    AssistanceFile toAssistanceFile(AssistanceFileDTO assistanceFileDTO);


    ContractOptionDTO toContractOptionDTO(ContractOption contractOption);
    ContractOption toContractOption(ContractOptionDTO contractOptionDTO);
    Set<ContractOptionDTO> contractOptionSetToContractOptionDTOSet(Set<ContractOption> contractOptions);
    Set<ContractOption> contractOptionDTOSetToContractOptionSet(Set<ContractOptionDTO> contractOptionDTOs);
}
