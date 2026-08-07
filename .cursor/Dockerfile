FROM eclipse-temurin:8-jdk-jammy

# System tools required by Cloud Agents plus this project's build.
# Java 8 is provided by the base image; the Maven Wrapper (mvnw) supplies Maven.
RUN apt-get update \
    && apt-get install -y --no-install-recommends \
        git \
        curl \
        ca-certificates \
        sudo \
    && rm -rf /var/lib/apt/lists/* \
    && useradd -ms /bin/bash ubuntu \
    && echo 'ubuntu ALL=(ALL) NOPASSWD:ALL' > /etc/sudoers.d/ubuntu \
    && chmod 0440 /etc/sudoers.d/ubuntu

USER ubuntu
