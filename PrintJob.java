package PrintJobQueueManagemen;

public class PrintJob {
    private String jobID;
    private String studentName;
    private String documentName;
    private int pages;

    public PrintJob(String jobID, String studentName,
                    String documentName, int pages) {

        this.jobID = jobID;
        this.studentName = studentName;
        this.documentName = documentName;
        this.pages = pages;
    }

    public String getJobID() {
        return jobID;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getDocumentName() {
        return documentName;
    }

    public int getPages() {
        return pages;
    }

    @Override
    public String toString() {
        return "Job ID: " + jobID +
                " | Student: " + studentName +
                " | Document: " + documentName +
                " | Pages: " + pages;
    }
}





