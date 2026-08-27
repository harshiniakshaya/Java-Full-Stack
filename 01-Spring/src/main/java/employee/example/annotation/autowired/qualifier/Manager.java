package employee.example.annotation.autowired.qualifier;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("qualifierManager")
public class Manager {
    @Autowired // field injection!
    @Qualifier("employee12345")
    private Employee employee;

    // this will also work! constructor injection :)
//    @Autowired
//    public Manager(Employee employee) {
//        this.employee = employee;
//    }

    @Override
    public String toString() {
        return "Manager{" +
                "employee=" + employee +
                '}';
    }
}
