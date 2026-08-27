package employee.example.componentscan;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    public static void main(String[] args) {
        ApplicationContext context =
                new ClassPathXmlApplicationContext("componentScan.xml");
        Employee employee = context.getBean("employee123", Employee.class);
        System.out.println(employee.toString());
    }
}
