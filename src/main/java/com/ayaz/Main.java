package com.ayaz;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.List;
import java.util.Scanner;

public class Main {
    private final SessionFactory sessionFactory;

    public Main() {
        Configuration configuration = new Configuration();
        configuration.addAnnotatedClass(Todo.class);
        configuration.configure("hibernate.cfg.xml");
        sessionFactory = configuration.buildSessionFactory();
    }

    public void insert(String todo, String description) {
        Transaction transaction = null;
        // Use try-with-resources to ensure the session is always closed.
        try (Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            session.persist(new Todo(todo, description, false));
            transaction.commit();
            System.out.println("Todo inserted successfully!");
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("Error inserting todo.");
            e.printStackTrace();
        }
    }

    public void delete(int id) {
        Transaction transaction = null;
        try (Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            Todo todo = session.find(Todo.class, id);
            if (todo != null) {
                session.remove(todo);
                transaction.commit();
                System.out.println("Todo deleted successfully!");
            } else {
                System.out.println("Todo with ID " + id + " not found.");
            }
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("Error deleting todo.");
            e.printStackTrace();
        }
    }

    public void update(int id, String newTitle, String newDescription, boolean done) {
        Transaction transaction = null;
        try (Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            Todo todo = session.find(Todo.class, id);
            if (todo != null) {
                todo.setTodo(newTitle);
                todo.setDescription(newDescription);
                todo.setDone(done);
                session.merge(todo);
                transaction.commit();
                System.out.println("Todo updated successfully!");
            } else {
                System.out.println("Todo with ID " + id + " not found.");
            }
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("Error updating todo.");
            e.printStackTrace();
        }
    }

    public void completeTodo(int id, boolean done) {
        Transaction transaction = null;
        try(Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            Todo todo = session.find(Todo.class, id);
            if (todo != null) {
                todo.setDone(done);
                session.merge(todo);
                transaction.commit();
                System.out.println("Todo Completed Successfully!");
            } else {
                System.out.println("Todo with ID " + id + " not found.");
            }
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("Error updating todo.");
            e.printStackTrace();
        }
    }

    public List<Todo> getAllTodos() {
        try (Session session = sessionFactory.openSession()) {
            // Use Jakarta Persistence Query Language (JPQL)
            return session.createQuery("from Todo", Todo.class).list();
        }
    }

    public Todo getTodoById(int id) {
        try (Session session = sessionFactory.openSession()) {
            return session.find(Todo.class, id);
        }
    }

    public void shutdown() {
        if (sessionFactory != null) {
            sessionFactory.close();
        }
    }

    public static void main(String[] args) {
        Main main = new Main();
        int choice;
        String todo;
        String description;
        String newDescription;
        boolean newDone;
        int id;
        Scanner scanner = new Scanner(System.in);

        do {
            System.out.println("1. Insert Todo");
            System.out.println("2. Delete Todo");
            System.out.println("3. Update Todo");
            System.out.println("4. Get All Todos");
            System.out.println("5. Get Todo by ID");
            System.out.println("6. Complete Todo");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                choice = -1;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter todo title: ");
                    todo = scanner.nextLine();
                    System.out.print("Enter todo description: ");
                    description = scanner.nextLine();
                    main.insert(todo, description);
                    break;
                case 2:
                    System.out.print("Enter todo ID to delete: ");
                    id = Integer.parseInt(scanner.nextLine());
                    main.delete(id);
                    break;
                case 3:
                    System.out.print("Enter todo ID to update: ");
                    id = Integer.parseInt(scanner.nextLine());
                    System.out.print("Enter new todo title: ");
                    todo = scanner.nextLine();
                    System.out.print("Enter new todo description: ");
                    newDescription = scanner.nextLine();
                    System.out.print("Enter new todo done status [true|false]: ");
                    newDone = scanner.nextBoolean();
                    scanner.nextLine(); // Consume the leftover newline
                    main.update(id, todo, newDescription, newDone);
                    break;
                case 4:
                    System.out.println("--- All Todos ---");
                    List<Todo> todos = main.getAllTodos();
                    if (todos == null || todos.isEmpty()) {
                        System.out.println("No todos found.");
                    } else {
                        todos.forEach(System.out::println);
                    }
                    System.out.println("-----------------");
                    break;
                case 5:
                    System.out.print("Enter todo ID to get: ");
                    id = Integer.parseInt(scanner.nextLine());
                    Todo foundTodo = main.getTodoById(id);
                    if (foundTodo != null) {
                        System.out.println("Found Todo: " + foundTodo);
                    } else {
                        System.out.println("Todo with ID " + id + " not found.");
                    }
                    break;
                case 6:
                    System.out.print("Enter todo ID to complete: ");
                    id = Integer.parseInt(scanner.nextLine());
                    main.completeTodo(id, true);
                    break;
                case 7:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
            System.out.println();
        } while (choice != 7);

        main.shutdown();
        scanner.close();
    }
}