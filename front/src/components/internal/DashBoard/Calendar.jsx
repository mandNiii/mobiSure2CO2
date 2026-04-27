import React from 'react';

const Calendar = ({ nextMeeting }) => {
    return (
        <section>
            <h2>Calendrier</h2>
            <p>Prochain rendez-vous: {nextMeeting}</p>
        </section>
    );
};

export default Calendar;