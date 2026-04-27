#!/bin/sh

# Remplacer les variables dans env.template.js et créer env.js
envsubst < /usr/share/nginx/html/env.template.js > /usr/share/nginx/html/env.js

# Exécuter le processus principal
exec "$@"