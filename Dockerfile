#FROM ubuntu:latest
#LABEL authors="Artem"
#
#ENTRYPOINT ["top", "-b"]

# Используем базовый образ OpenJDK 17
FROM openjdk:17

# Устанавливаем рабочую директорию внутри контейнера
WORKDIR /app

# Копируем собранный jar файл в контейнер
COPY ./target/bankcards-1.0.0.jar /app/app.jar

# Указываем команду для запуска приложения
ENTRYPOINT ["java", "-jar", "app.jar"]