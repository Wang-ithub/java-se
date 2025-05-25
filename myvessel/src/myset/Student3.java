package myset;

public class Student3 implements Comparable<Student3>{
    private String name;
    private int age;
    private int Chinese;
    private int Math;
    private int Engish;

    public Student3() {
    }

    public Student3(String name, int age, int Chinese, int Math, int Engish) {
        this.name = name;
        this.age = age;
        this.Chinese = Chinese;
        this.Math = Math;
        this.Engish = Engish;
    }

    /**
     * 获取
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * 设置
     * @param name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * 获取
     * @return age
     */
    public int getAge() {
        return age;
    }

    /**
     * 设置
     * @param age
     */
    public void setAge(int age) {
        this.age = age;
    }

    /**
     * 获取
     * @return Chinese
     */
    public int getChinese() {
        return Chinese;
    }

    /**
     * 设置
     * @param Chinese
     */
    public void setChinese(int Chinese) {
        this.Chinese = Chinese;
    }

    /**
     * 获取
     * @return Math
     */
    public int getMath() {
        return Math;
    }

    /**
     * 设置
     * @param Math
     */
    public void setMath(int Math) {
        this.Math = Math;
    }

    /**
     * 获取
     * @return Engish
     */
    public int getEngish() {
        return Engish;
    }

    /**
     * 设置
     * @param Engish
     */
    public void setEngish(int Engish) {
        this.Engish = Engish;
    }

    public String toString() {
        return "Student3{name = " + name + ", age = " + age + ", Chinese = " + Chinese + ", Math = " + Math + ", Engish = " + Engish + "}";
    }

    @Override
    public int compareTo(Student3 o2) {
        //先按总分排
        int i=o2.getSum()-this.getSum();
        //总分一样按语文排
        i=i==0?this.getChinese()-o2.getChinese():i;
        //语文一样按数学排
        i=i==0?this.getMath()-o2.getMath():i;
        //数学一样按英语排
        i=i==0?this.getEngish()-o2.getEngish():i;
        //英语一样按年龄排
        i=i==0?this.getAge()-o2.getAge():i;
        //年龄一样按姓名字母排
        i=i==0?this.getName().compareTo(o2.getName()):i;
        //都一样，默认是同一个学生
        return i;
    }

    //求总分
    public int getSum() {
        int sum=Chinese + Math + Engish;
        return sum;
    }
}
