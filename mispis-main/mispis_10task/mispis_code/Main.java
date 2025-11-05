import java.util.Date;

public class Main {
    public static void main(String[] args) {
        // Регистрация сотрудников
        AdministrativeEmployee admin = new AdministrativeEmployee(1001, "Иван Петров", "ivan@univ.edu");
        University.registerEmployee();

        ResearchAssociate ra1 = new ResearchAssociate(1002, "Анна Сидорова", "anna@univ.edu", "Искусственный интеллект");
        University.registerEmployee();

        // Создание проекта
        Project aiProject = new Project("AI for Education", new Date(), new Date(System.currentTimeMillis() + 1000L * 60 * 60 * 24 * 30)); // +30 дней

        // Участие в проекте
        new Participation(ra1, aiProject, 20);

        // Кафедра и факультет
        Institute institute = new Institute("Кафедра ИТ", "ул. Университетская, 1");
        Faculty faculty = new Faculty("ФКН", admin);
        faculty.addInstitute(institute);

        // Привязка научного сотрудника к кафедре
        ra1.addInstitute(institute);

        // Университет
        University uni = new University("ВГУ");
        uni.addFaculty(faculty);

        // Курс
        Course course = new Course(501, "Машинное обучение", 4.0f);
        ra1.teachCourse(course);

        // Вывод информации
        System.out.println("=== Университет: " + uni.getName() + " ===");
        System.out.println("Всего сотрудников: " + University.getTotalEmployees());
        System.out.println("Факультет: " + faculty.getName() + ", Декан: " + faculty.getDean().getName());
        System.out.println("Кафедра: " + institute.getName() + ", Адрес: " + institute.getAddress());
        System.out.println("Научный сотрудник: " + ra1.getName() + ", Область: " + ra1.getFieldOfStudy());
        System.out.println("Участвует в проекте: " + aiProject.getName() + " (" + ra1.getParticipations().get(0).getHours() + " ч/нед)");
        System.out.println("Ведёт курс: " + course.getName() + " (ID: " + course.getId() + ", " + course.getWeeklyDuration() + " ч/нед)");
    }
}