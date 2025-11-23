FROM maven:eclipse-temurin AS builder

ENV DEBIAN_FRONTEND=noninteractive

WORKDIR /app

# Compile PaperMC downloader
RUN git clone https://github.com/RyanJ93/papermc-downloader.git && \
    cd papermc-downloader && \
    mvn clean package

# Compile launcher script
COPY assets/Launcher.java /app/Launcher.java
RUN javac /app/Launcher.java

FROM enricosola/distroless-zulu-jre:25

COPY --from=builder /app/papermc-downloader/target/papermc-downloader.jar /bin/papermc-downloader.jar
COPY --from=builder /app/Launcher.class /bin/Launcher.class

USER 1000:1000

WORKDIR /data

CMD ["java", "-cp", "/bin", "Launcher"]
