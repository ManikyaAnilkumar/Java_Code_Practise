class TypeOfVariables {

    int deptId = 98567;
    static String company = "Google";
    public static void main(String args[]) {
        TypeOfVariables employes = new TypeOfVariables();  
        employes.employe();  
    }
    public void employe() {
        
        String name = "Manikya";

        System.out.println("Name of the Employee: " + name);
        System.out.println("Dept Id of the Employee: " + deptId);
        System.out.println("Company name of the Employee: " + company);
    }

    
}
