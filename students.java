public class students {
    public int age;
    public String name;
    public int weight; 

    public students(int age , String  name,int weight){
        this.age = age;
        this.name = name;
        this.weight = weight;
    }

    public String toString(){
        return "Students{" + "age=" + age
                "name=" + name + 
                ", weight=" + weight +
                '}';
    }
    
    public  int getage(int age){
       return age; 
    }

    public  String getname(String name){
       return name;
    }
    public  int getweight(int weight){
        return weight;
    }

     public  void setage(int age){
       this.age = age; 
    }

    public  void setname(String name){
       this.name = name;
    }
    public  void setweight(int weight){
        this.weight = weight;
    }
}
