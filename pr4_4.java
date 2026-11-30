/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

/**
Используйте иерархию классов, созданную во втором задании.

Создайте массив родительского типа.
Разместите в нём минимум по два объекта каждого производного класса.
Обработайте весь массив одним циклом.
Вызовите внутри цикла общий переопределённый метод.
Выведите объекты через toString().
Вычислите общий результат выбранной предметной области и укажите способ его расчёта в описании программы.
 */

import java.time.LocalDate;
import com.mycompany.main.pr4_2.Task;
import com.mycompany.main.pr4_2.StudyTask;
import com.mycompany.main.pr4_2.WorkTask;
import com.mycompany.main.pr4_2.PersonalTask;
import com.mycompany.main.pr4_2.Priority;
import com.mycompany.main.pr4_2.Status;

public class pr4_4 {
    public static void main() {
        pr4_2 p = new pr4_2();
        var tasks = new Task[] {
                p.new StudyTask(
                "Курсовая по ООП",
                "Спроектировать иерархию классов",
                Priority.HIGH,
                LocalDate.now().plusDays(3),
                Status.IN_PROGRESS,
                "Объектно-ориентированное программирование",
                1.5
            ),
            p.new StudyTask(
                "Лабораторная по БД",
                "Написать SQL-запросы с JOIN",
                Priority.MEDIUM,
                LocalDate.now().plusDays(5),
                Status.TODO,
                "Базы данных",
                1.2
            ),
            p.new WorkTask(
                "Релиз платёжного шлюза",
                "Обновить API и провести нагрузочное тестирование",
                Priority.HIGH,
                LocalDate.now().plusDays(2),
                Status.IN_PROGRESS,
                "FinTech Core",
                true
            ),
            p.new WorkTask(
                "Рефакторинг логгера",
                "Перевести логирование на асинхронный режим",
                Priority.LOW,
                LocalDate.now().plusDays(10),
                Status.DONE,
                "Internal Tools",
                false
            ),
            p.new PersonalTask(
                "Записаться к стоматологу",
                "Плановый осмотр",
                Priority.MEDIUM,
                LocalDate.now().plusDays(4),
                Status.TODO,
                "Клиника на Ленина"
            ),
            p.new PersonalTask(
                "Купить продукты",
                "Список покупок на неделю",
                Priority.LOW,
                LocalDate.now().plusDays(1),
                Status.TODO,
                "Супермаркет"
            )
        };

        double totalUrgencyLoad = 0.0;
        int activeTasksCount = 0;

        System.out.println("=== Пакетная обработка всех задач в едином цикле ===\n");

        // Обработка всего массива одним циклом
        for (Task task : tasks) {
            // вызов общего переопределённого метода (полиморфизм)
            System.out.println("Описание: " + task.getDescription());

            // вывод объекта через toString()
            System.out.println("Объект (toString): " + task);

            // накопление данных для расчёта общего результата предметной области
            double currentUrgency = task.calculateUrgencyScore();
            totalUrgencyLoad += currentUrgency;

            if (task.getStatus() != Status.DONE) {
                activeTasksCount++;
            }

            System.out.println("--------------------------------------------------");
        }

        // вычисление итоговых показателей предметной области
        double averageActiveUrgency = activeTasksCount > 0
                ? totalUrgencyLoad / activeTasksCount
                : 0.0;

        System.out.println("\n=== Итоговый результат предметной области ===");
        System.out.println("Всего задач обработано: " + tasks.length);
        System.out.println("Активных (незавершённых) задач: " + activeTasksCount);
        System.out.printf("Суммарный индекс нагрузки: %.2f%n", totalUrgencyLoad);
        System.out.printf("Средняя срочность активных задач: %.2f%n", averageActiveUrgency);
    }
}
