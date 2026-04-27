export const formatDate = (input, withTime = false) => {
    if (!input) return '';
    const date = new Date(input);
    const day = date.toLocaleDateString('fr-FR');
    const time = date.toLocaleTimeString('fr-FR', { hour: '2-digit', minute: '2-digit', second: '2-digit' });
    return withTime ? `${day} ${time}` : day;
};