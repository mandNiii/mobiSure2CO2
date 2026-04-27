const API_BASE_URL = window._env_?.REACT_APP_API_BASE_URL || 'http://localhost:8080';
export const APIs = {
  API_BASE_URL
};

export const AUTHORITIES = {
  ADMIN: 'ROLE_ADMIN',
  CLIENT: 'ROLE_CLIENT',
  INTERNAL: 'ROLE_INTERNAL_USER'
};