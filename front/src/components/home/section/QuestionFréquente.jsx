import React from 'react';
import labelsHome from '../../../labels/LabelsHome';
const questions = Object.values(labelsHome.faq).filter(question => question.question && question.answer);

const QuestionFrequent = () => {
    return (
        <div className="py-5">
            <h2 className="text-center text-primary mb-4">Questions fréquentes sur l’assurance mobilité</h2>
            <div className="row">
                {questions.map((question, index) => (
                    <div className={`col-md-${index === questions.length - 1 ? '12' : '6'} mb-4`} key={index}>
                        <h5 className="text-primary">{question.question}</h5>
                        <p className="text-muted">{question.answer}</p>
                    </div>
                ))}
            </div>
        </div>
    );
};

export default QuestionFrequent;