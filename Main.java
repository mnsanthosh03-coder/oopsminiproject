import java.util.*;

class User {
    String name, email;

    User(String name, String email) {
        this.name = name;
        this.email = email;
    }
}

class Job {
    String title, company, description;

    Job(String title, String company, String description) {
        this.title = title;
        this.company = company;
        this.description = description;
    }

    void displayJob() {
        System.out.println("Job Title: " + title);
        System.out.println("Company: " + company);
        System.out.println("Description: " + description);
    }
}

class JobSeeker extends User {
    List<Job> appliedJobs = new ArrayList<>();

    JobSeeker(String name, String email) {
        super(name, email);
    }

    void applyJob(Job job) {
        appliedJobs.add(job);
        System.out.println(name + " applied for " + job.title + " at " + job.company);
    }
}

class Employer extends User {
    List<Job> postedJobs = new ArrayList<>();

    Employer(String name, String email) {
        super(name, email);
    }

    void postJob(Job job) {
        postedJobs.add(job);
        System.out.println("Job posted: " + job.title + " at " + job.company);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Job> jobs = new ArrayList<>();
        List<JobSeeker> seekers = new ArrayList<>();

        Employer emp = new Employer("TechCorp HR", "hr@techcorp.com");
        emp.postJob(new Job("Software Developer", "TechCorp", "Develop and maintain software"));
        emp.postJob(new Job("Data Analyst", "TechCorp", "Analyze company data"));

        jobs.addAll(emp.postedJobs);

        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        System.out.print("Enter your email: ");
        String email = sc.nextLine();

        JobSeeker js = new JobSeeker(name, email);
        seekers.add(js);

        System.out.println("\nAvailable Jobs:");
        for (int i = 0; i < jobs.size(); i++) {
            System.out.println((i + 1) + ". " + jobs.get(i).title + " at " + jobs.get(i).company);
        }

        System.out.print("Enter job number to apply: ");
        int choice = sc.nextInt();
        sc.nextLine(); // consume newline

        if (choice > 0 && choice <= jobs.size()) {
            js.applyJob(jobs.get(choice - 1));
        } else {
            System.out.println("Invalid choice!");
        }

        sc.close();
        System.out.println("Application Submitted Successfully!");
    }
}
