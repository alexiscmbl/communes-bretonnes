# Image avec Java 17 et OpenJFX pour l'application Communes Bretonnes
FROM ubuntu:22.04

ENV DEBIAN_FRONTEND=noninteractive \
    LANG=C.UTF-8 \
    LC_ALL=C.UTF-8

# Java 17 + OpenJFX (interface JavaFX)
RUN apt-get update && apt-get install -y --no-install-recommends \
    openjdk-17-jdk \
    openjfx \
    && rm -rf /var/lib/apt/lists/*

WORKDIR /app

# Dépendances (MySQL connector uniquement ; JavaFX vient du paquet openjfx)
COPY lib/mysql-connector-j-8.4.0.jar /app/lib/

# Sources
COPY src/ /app/src/

# Compilation (UTF-8 pour les caractères accentués dans les sources)
RUN mkdir -p /app/build \
    && JAVAFX_CP=$(echo /usr/share/openjfx/lib/*.jar | tr ' ' ':') \
    && javac -encoding UTF-8 \
       -cp "/app/lib/mysql-connector-j-8.4.0.jar:$JAVAFX_CP" \
       -sourcepath /app/src \
       -d /app/build \
       $(find /app/src -name '*.java')

# Les ressources doivent être à la racine du classpath pour getResource("/fxml/...")
RUN cp -r /app/src/resources/fxml /app/build/ \
    && cp -r /app/src/resources/css /app/build/ \
    && cp -r /app/src/resources/images /app/build/

# Lancement : JavaFX doit être sur le module path (--module-path), pas seulement le classpath
ENV JAVAFX_LIB=/usr/share/openjfx/lib

CMD ["sh", "-c", "exec java --module-path \"$JAVAFX_LIB\" --add-modules javafx.controls,javafx.fxml,javafx.graphics -cp \"/app/build:/app/lib/mysql-connector-j-8.4.0.jar\" view.CBApp"]
