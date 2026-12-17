class Register{
    int id;
    String name;
    static int registerCount;
    Register(int id,String name){
        this.id=id;
        this.name=name;
        registerCount++;
    }
    void display(){
        System.out.println("id :"+id);
        System.out.println("Name :"+name);

    }
}
public class StudentReg {
    public static void main(String[] args){
        Register o1=new Register(1,"madhan");
        Register o2=new Register(2,"bharath");
        Register o3=new Register(3,"magesh");
        Register o4=new Register(4,"akash");
        o1.display();
        o2.display();
        o3.display();
        o4.display();
        System.out.println("Total no of students Registered :"+Register.registerCount);
    }
}