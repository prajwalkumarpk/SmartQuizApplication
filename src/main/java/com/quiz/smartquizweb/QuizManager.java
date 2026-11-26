package com.quiz.smartquizweb;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class QuizManager {

    private List<Question> questions;
    private int score;

    public QuizManager() {

        List<Question> questionBank = new ArrayList<>();

        // Question 1
        questionBank.add(new Question(
            "Which language is platform independent?",
            new String[]{"C", "Java", "C++", "Assembly"}, 2));

        // Question 2
        questionBank.add(new Question(
            "Who developed Java?",
            new String[]{"Microsoft", "Google", "Sun Microsystems", "IBM"}, 3));

        // Question 3
        questionBank.add(new Question(
            "Which keyword is used to inherit a class in Java?",
            new String[]{"implements", "extends", "inherits", "super"}, 2));

        // Question 4
        questionBank.add(new Question(
            "Which data type stores true or false?",
            new String[]{"int", "char", "boolean", "float"}, 3));

        // Question 5
        questionBank.add(new Question(
            "Which method is the entry point of a Java program?",
            new String[]{"start()", "run()", "main()", "execute()"}, 3));

        // Question 6
        questionBank.add(new Question(
            "Which collection allows duplicate elements?",
            new String[]{"Set", "ArrayList", "HashSet", "TreeSet"}, 2));

        // Question 7
        questionBank.add(new Question(
            "Which symbol is used to end a Java statement?",
            new String[]{".", ":", ";", ","}, 3));

        // Question 8
        questionBank.add(new Question(
            "Which concept hides internal implementation details?",
            new String[]{"Inheritance", "Encapsulation", "Polymorphism", "Looping"}, 2));

        // Question 9
        questionBank.add(new Question(
            "Which keyword creates an object in Java?",
            new String[]{"class", "new", "this", "static"}, 2));

        // Question 10
        questionBank.add(new Question(
            "Which loop executes at least once?",
            new String[]{"for", "while", "do-while", "foreach"}, 3));

        // Question 11
        questionBank.add(new Question(
            "What is the capital of India?",
            new String[]{"Mumbai", "New Delhi", "Bengaluru", "Chennai"}, 2));

        // Question 12
        questionBank.add(new Question(
            "Which is the largest planet in our solar system?",
            new String[]{"Earth", "Mars", "Jupiter", "Venus"}, 3));

        // Question 13
        questionBank.add(new Question(
            "How many continents are there?",
            new String[]{"5", "6", "7", "8"}, 3));

        // Question 14
        questionBank.add(new Question(
            "Which planet is known as the Red Planet?",
            new String[]{"Venus", "Mars", "Saturn", "Mercury"}, 2));

        // Question 15
        questionBank.add(new Question(
            "What is the national animal of India?",
            new String[]{"Lion", "Elephant", "Bengal Tiger", "Leopard"}, 3));

        // Question 16
        questionBank.add(new Question(
            "Which gas do plants absorb?",
            new String[]{"Oxygen", "Carbon dioxide", "Nitrogen", "Hydrogen"}, 2));

        // Question 17
        questionBank.add(new Question(
            "How many days are there in a leap year?",
            new String[]{"365", "366", "364", "360"}, 2));

        // Question 18
        questionBank.add(new Question(
            "Which is the fastest land animal?",
            new String[]{"Lion", "Horse", "Cheetah", "Tiger"}, 3));

        // Question 19
        questionBank.add(new Question(
            "Which ocean is the largest?",
            new String[]{"Atlantic", "Indian", "Arctic", "Pacific"}, 4));

        // Question 20
        questionBank.add(new Question(
            "What is the chemical symbol of Gold?",
            new String[]{"Ag", "Au", "Fe", "Go"}, 2));

        // Question 21
        questionBank.add(new Question(
            "Which device is known as the brain of a computer?",
            new String[]{"RAM", "Monitor", "CPU", "Keyboard"}, 3));

        // Question 22
        questionBank.add(new Question(
            "What does RAM stand for?",
            new String[]{"Read Access Memory", "Random Access Memory",
                         "Run Access Memory", "Rapid Action Memory"}, 2));

        // Question 23
        questionBank.add(new Question(
            "Which of these is an operating system?",
            new String[]{"Python", "Windows", "HTML", "Java"}, 2));

        // Question 24
        questionBank.add(new Question(
            "What does URL stand for?",
            new String[]{"Uniform Resource Locator", "Universal Record Link",
                         "United Resource Location", "Uniform Read Link"}, 1));

        // Question 25
        questionBank.add(new Question(
            "Which company developed the Android operating system?",
            new String[]{"Apple", "Microsoft", "Google", "Intel"}, 3));

        // Question 26
        questionBank.add(new Question(
            "Which number system uses only 0 and 1?",
            new String[]{"Decimal", "Binary", "Octal", "Hexadecimal"}, 2));

        // Question 27
        questionBank.add(new Question(
            "What does HTML stand for?",
            new String[]{"Hyper Text Markup Language",
                         "High Text Machine Language",
                         "Hyper Transfer Main Language",
                         "Home Tool Markup Language"}, 1));

        // Question 28
        questionBank.add(new Question(
            "Which of these is an input device?",
            new String[]{"Monitor", "Printer", "Keyboard", "Speaker"}, 3));

        // Question 29
        questionBank.add(new Question(
            "Which protocol is used for secure web browsing?",
            new String[]{"HTTP", "FTP", "HTTPS", "SMTP"}, 3));

        // Question 30
        questionBank.add(new Question(
            "What does AI stand for?",
            new String[]{"Automated Internet", "Artificial Intelligence",
                         "Advanced Interface", "Applied Information"}, 2));

        // Question 31
        questionBank.add(new Question(
            "Who is known as the Father of Computers?",
            new String[]{"Alan Turing", "Charles Babbage",
                         "Bill Gates", "Tim Berners-Lee"}, 2));

        // Question 32
        questionBank.add(new Question(
            "Which language is mainly used for styling web pages?",
            new String[]{"HTML", "CSS", "Java", "SQL"}, 2));

        // Question 33
        questionBank.add(new Question(
            "Which of these is a database management system?",
            new String[]{"MySQL", "Windows", "Chrome", "Linux"}, 1));

        // Question 34
        questionBank.add(new Question(
            "What does CPU stand for?",
            new String[]{"Central Processing Unit",
                         "Computer Personal Unit",
                         "Central Program Utility",
                         "Control Processing User"}, 1));

        // Question 35
        questionBank.add(new Question(
            "Which memory is volatile?",
            new String[]{"ROM", "Hard Disk", "RAM", "SSD"}, 3));

        // Question 36
        questionBank.add(new Question(
            "Which keyword is used to create a subclass in Java?",
            new String[]{"extends", "static", "final", "private"}, 1));

        // Question 37
        questionBank.add(new Question(
            "Which exception occurs when dividing an integer by zero?",
            new String[]{"IOException", "ArithmeticException",
                         "NullPointerException", "ClassNotFoundException"}, 2));

        // Question 38
        questionBank.add(new Question(
            "Which access modifier provides the widest accessibility?",
            new String[]{"private", "protected", "default", "public"}, 4));

        // Question 39
        questionBank.add(new Question(
            "Which keyword prevents a class from being inherited?",
            new String[]{"static", "final", "abstract", "super"}, 2));

        // Question 40
        questionBank.add(new Question(
            "Which interface is commonly used for sorting objects in Java?",
            new String[]{"Runnable", "Comparable", "Serializable", "Cloneable"}, 2));

        // Question 41
        questionBank.add(new Question(
            "What is the result of 10 % 3 in Java?",
            new String[]{"0", "1", "2", "3"}, 2));

        // Question 42
        questionBank.add(new Question(
            "Which method converts a string to an integer?",
            new String[]{"Integer.parseInt()", "String.toInt()",
                         "Integer.convert()", "parse.String()"}, 1));

        // Question 43
        questionBank.add(new Question(
            "Which keyword refers to the current object?",
            new String[]{"super", "this", "self", "current"}, 2));

        // Question 44
        questionBank.add(new Question(
            "Which feature allows the same method name with different parameters?",
            new String[]{"Overriding", "Overloading", "Inheritance", "Abstraction"}, 2));

        // Question 45
        questionBank.add(new Question(
            "Which block is used to handle exceptions?",
            new String[]{"try-catch", "if-else", "switch-case", "for-loop"}, 1));

        // Question 46
        questionBank.add(new Question(
            "Which company created the Java programming language?",
            new String[]{"Sun Microsystems", "Apple", "Meta", "Amazon"}, 1));

        // Question 47
        questionBank.add(new Question(
            "Which of these is a Java framework?",
            new String[]{"Spring Boot", "Photoshop", "Excel", "PowerPoint"}, 1));

        // Question 48
        questionBank.add(new Question(
            "Which operator checks equality in Java?",
            new String[]{"=", "==", "!=", "&&"}, 2));

        // Question 49
        questionBank.add(new Question(
            "Which keyword is used to define an interface implementation?",
            new String[]{"extends", "implements", "interface", "package"}, 2));

        // Question 50
        questionBank.add(new Question(
            "Which method is used to find the length of a String in Java?",
            new String[]{"size()", "count()", "length()", "getSize()"}, 3));


        // Randomly shuffle all 50 questions
        Collections.shuffle(questionBank);

        // Select 10 random questions
        questions = new ArrayList<>(
                questionBank.subList(0, 10)
        );

        score = 0;
    }

    public List<Question> getQuestions() {
        return questions;
    }

    public int getScore() {
        return score;
    }

    public int getTotalQuestions() {
        return questions.size();
    }

    public void calculateScore(boolean correct) {
        if (correct) {
            score++;
        }
    }
}