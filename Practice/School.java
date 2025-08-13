//Constructor calling another constructor using this() keyword.


class School {
    String subject;
    int total;

   
    public School(String _subject) {
        this(_subject, 4); 
    }

    
    public School(String _subject, int _total) {
        subject = _subject;
        total = _total;
    }

    public static void main(String args[]) {
        School Teacher1 = new School("Maths");        
        School Teacher2 = new School("Maths", 5);     

        System.out.println("Subject: " + Teacher1.subject + ", Total Class: " + Teacher1.total);
        System.out.println("Subject: " + Teacher2.subject + ", Total Class: " + Teacher2.total);
    }
}
