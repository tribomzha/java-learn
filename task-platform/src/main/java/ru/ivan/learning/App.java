
package ru.ivan.learning;

import org.apache.commons.lang3.StringUtils;

public class App {

    public static void main(String[] args) {

        String border = "=================================";
        String appName = "Task Execution Platform";
        String javaVerText = System.getProperty("java.version");
        String appVerText = System.getProperty("project.version");
        String taskStatus = "READY";
        String taskName = "Default Task";
        if (args.length != 0){
            taskName = args[0];
        }

        String normalizedTaskName =
                StringUtils.normalizeSpace(taskName);

        String outputInfo = (
                border + "\n" +
                appName + "\n" +
                border + "\n" +
                "Application version: " + appVerText + "\n" +
                "Java version: " + javaVerText + "\n" +
                "Task name: " + normalizedTaskName + "\n" +
                "Status: " + taskStatus + "\n" +
                 border);

        System.out.println(outputInfo);
    }
}

