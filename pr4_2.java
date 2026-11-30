/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

/**
Создайте иерархию Task → StudyTask, WorkTask, PersonalTask.

В базовом классе разместите название, описание, приоритет, срок и статус.
Добавьте в наследников собственные параметры.
Реализуйте общий метод getDescription().
Реализуйте toString(), equals() и hashCode() в базовом классе.
В производных классах переопределяйте эти методы только при необходимости учитывать дополнительные поля.
Создайте экземпляры всех производных классов и сохраните их в переменных родительского типа.
Покажите, что результат общего метода зависит от фактического типа объекта.
Если используется расчётная формула, выберите её самостоятельно и укажите в описании программы.
 */

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.concurrent.ThreadLocalRandom;
import java.util.Objects;

public class pr4_2 {


    enum Priority {
        LOW(1), MEDIUM(2), HIGH(3);

        private final int weight;

        Priority(int weight) {
            this.weight = weight;
        }

        public int getWeight() {
            return weight;
        }
    }

    enum Status {
        TODO, IN_PROGRESS, DONE
    }

    public abstract class Task {
        private final String title;
        private final String description;
        private final Priority priority;
        private final LocalDate deadline;
        private Status status;

        public Task(String title, String description, Priority priority, LocalDate deadline, Status status) {
            if (title == null || title.trim().isEmpty()) {
                throw new IllegalArgumentException("Название задачи не может быть пустым");
            }
            this.title = title;
            this.description = description != null ? description : "";
            this.priority = Objects.requireNonNull(priority, "Приоритет обязателен");
            this.deadline = Objects.requireNonNull(deadline, "Срок выполнения обязателен");
            this.status = Objects.requireNonNull(status, "Статус обязателен");
        }

        public String getTitle() { return title; }
        public String getDescriptionText() { return description; }
        public Priority getPriority() { return priority; }
        public LocalDate getDeadline() { return deadline; }
        public Status getStatus() { return status; }

        public void setStatus(Status status) {
            this.status = Objects.requireNonNull(status);
        }

        public double calculateUrgencyScore() {
            if (status == Status.DONE) {
                    return 0.0;
                }

            Priority[] priorities = Priority.values();
            Priority randomPriority = priorities[ThreadLocalRandom.current().nextInt(priorities.length)];

            long daysLeft = ChronoUnit.DAYS.between(LocalDate.now(), deadline);
            long effectiveDays = Math.max(1, daysLeft);
            return (randomPriority.getWeight() * 10.0) / effectiveDays;
            /*
            long daysLeft = ChronoUnit.DAYS.between(LocalDate.now(), deadline);
            long effectiveDays = Math.max(1, daysLeft);
            return (priority.getWeight() * 10.0) / effectiveDays;
            */
        }

        public String getDescription() {
            return String.format(
                "Задача: '%s' | Описание: %s | Приоритет: %s | Срок: %s | Статус: %s | Срочность: %.2f",
                title, description, priority, deadline, status, calculateUrgencyScore()
            );
        }

        @Override
        public String toString() {
            return getClass().getSimpleName() + "{" +
                    "title='" + title + '\'' +
                    ", priority=" + priority +
                    ", deadline=" + deadline +
                    ", status=" + status +
                    '}';
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Task task = (Task) o;
            return Objects.equals(title, task.title) &&
                    Objects.equals(description, task.description) &&
                    priority == task.priority &&
                    Objects.equals(deadline, task.deadline) &&
                    status == task.status;
        }

        @Override
        public int hashCode() {
            return Objects.hash(title, description, priority, deadline, status);
        }
    }

    class StudyTask extends Task {
        private final String subject;
        private final double difficultyCoefficient; // от 1 до 2

        public StudyTask(String title, String description, Priority priority, LocalDate deadline, Status status,
                         String subject, double difficultyCoefficient) {
            super(title, description, priority, deadline, status);
            if (subject == null || subject.trim().isEmpty()) {
                throw new IllegalArgumentException("Предмет не может быть пустым");
            }
            if (difficultyCoefficient < 1.0 || difficultyCoefficient > 2.0) {
                throw new IllegalArgumentException("Коэффициент сложности должен быть от 1.0 до 2.0");
            }
            this.subject = subject;
            this.difficultyCoefficient = difficultyCoefficient;
        }

        @Override
        public double calculateUrgencyScore() {
            return super.calculateUrgencyScore() * difficultyCoefficient;
        }

        @Override
        public String getDescription() {
            return "[Учёба: " + subject + ", сложность x" + difficultyCoefficient + "] " + super.getDescription();
        }

        @Override
        public String toString() {
            return super.toString() + " [subject='" + subject + "', difficulty=" + difficultyCoefficient + "]";
        }

        @Override
        public boolean equals(Object o) {
            if (!super.equals(o)) return false;
            StudyTask studyTask = (StudyTask) o;
            return Double.compare(studyTask.difficultyCoefficient, difficultyCoefficient) == 0 &&
                    Objects.equals(subject, studyTask.subject);
        }

        @Override
        public int hashCode() {
            return Objects.hash(super.hashCode(), subject, difficultyCoefficient);
        }
    }

    class WorkTask extends Task {
        private final String projectName;
        private final boolean isClientFacing;

        public WorkTask(String title, String description, Priority priority, LocalDate deadline, Status status,
                        String projectName, boolean isClientFacing) {
            super(title, description, priority, deadline, status);
            this.projectName = Objects.requireNonNull(projectName);
            this.isClientFacing = isClientFacing;
        }

        @Override
        public String getDescription() {
            String clientTag = isClientFacing ? "Внешний заказчик" : "Внутренняя задача";
            return "[Работа: проект '" + projectName + "' (" + clientTag + ")] " + super.getDescription();
        }

        @Override
        public String toString() {
            return super.toString() + " [project='" + projectName + "', clientFacing=" + isClientFacing + "]";
        }

        @Override
        public boolean equals(Object o) {
            if (!super.equals(o)) return false;
            WorkTask workTask = (WorkTask) o;
            return isClientFacing == workTask.isClientFacing &&
                    Objects.equals(projectName, workTask.projectName);
        }

        @Override
        public int hashCode() {
            return Objects.hash(super.hashCode(), projectName, isClientFacing);
        }
    }

    class PersonalTask extends Task {
        private final String location;

        public PersonalTask(String title, String description, Priority priority, LocalDate deadline, Status status,
                            String location) {
            super(title, description, priority, deadline, status);
            this.location = location != null ? location : "Не указана";
        }

        @Override
        public String getDescription() {
            return "[Личное | Локация: " + location + "] " + super.getDescription();
        }

        @Override
        public String toString() {
            return super.toString() + " [location='" + location + "']";
        }

        @Override
        public boolean equals(Object o) {
            if (!super.equals(o)) return false;
            PersonalTask that = (PersonalTask) o;
            return Objects.equals(location, that.location);
        }

        @Override
        public int hashCode() {
            return Objects.hash(super.hashCode(), location);
        }
    }

    public void main() {
        Task study = new StudyTask(
                "Курсовая работа",
                "Реализовать иерархию классов на Java",
                Priority.HIGH,
                LocalDate.now().plusDays(3),
                Status.IN_PROGRESS,
                "ООП",
                1.5
        );

        Task work = new WorkTask(
                "Релиз API v2.0",
                "Деплой на production-сервер",
                Priority.HIGH,
                LocalDate.now().plusDays(2),
                Status.TODO,
                "FinTech Core",
                true
        );

        Task personal = new PersonalTask(
                "Купить продукты",
                "Список на неделю",
                Priority.LOW,
                LocalDate.now().plusDays(1),
                Status.TODO,
                "Супермаркет у дома"
        );

        Task[] tasks = {study, work, personal};

        System.out.println("=== Демонстрация полиморфизма getDescription() ===");
        for (Task task : tasks) {
            System.out.println(task.getDescription());
        }

        System.out.println("\n=== Демонстрация toString() ===");
        for (Task task : tasks) {
            System.out.println(task);
        }

        System.out.println("\n=== Проверка equals() и hashCode() ===");
        Task studyDuplicate = new StudyTask(
                "Курсовая работа",
                "Реализовать иерархию классов на Java",
                Priority.HIGH,
                LocalDate.now().plusDays(3),
                Status.IN_PROGRESS,
                "ООП",
                1.5
        );

        Task studyDifferentSubject = new StudyTask(
                "Курсовая работа",
                "Реализовать иерархию классов на Java",
                Priority.HIGH,
                LocalDate.now().plusDays(3),
                Status.IN_PROGRESS,
                "Базы данных",
                1.5
        );

        System.out.println("study.equals(studyDuplicate): " + study.equals(studyDuplicate)); // true
        System.out.println("hashCode совпадает: " + (study.hashCode() == studyDuplicate.hashCode())); // true
        System.out.println("study.equals(studyDifferentSubject): " + study.equals(studyDifferentSubject)); // false
    }

}
