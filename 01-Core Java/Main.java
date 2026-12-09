public class Main {
    public static void main(String[] args){
        // Student class
//        Student st=new Student();
//        Student st1=new Student("Yuva",01,99.9,"ECE");
//        st1.printStudentDetails();
//        st.setName("Arthi");
//        st.setID(02);
//        System.out.println("Name: "+st.getName()+"\nId: "+st.getId());

        //Bank
        Bank bk=new Bank("234567","Yuvareshma",2500);
        System.out.println("Bank balance: "+bk.getAccountBalance());
        bk.deposit(90);
        System.out.println("Bank balance after deposit: "+bk.getAccountBalance());
        bk.withdraw(990.10);
        System.out.println("Bank balance after withdrawal: "+bk.getAccountBalance());
    }
}
