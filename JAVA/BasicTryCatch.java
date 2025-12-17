public class BasicTryCatch {
    public static void main(string[] args){
       int a=10;
       int b=0;
       try{
        int result = a / b;
        System.out.println("result:"+result);
}  
catch (Exception e){
    System.out.println("caught the exception" + e.getMessage());
}

}
}