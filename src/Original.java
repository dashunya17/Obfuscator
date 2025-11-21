import java.util.Scanner;
//пераоначальный код
public class Original {
    public static class FanTorpedoException extends Exception{
    public FanTorpedoException (String message){
        super (message);
    }
}
//метод для вывода, что пользователь не фанат торпедо
    public static class TorpedoChecker{
        private static final String Checker = "Торпедо";

        public static void checkCommand(String command) throws FanTorpedoException{
            if(!Checker.equalsIgnoreCase(command)){
                throw new FanTorpedoException("Вы ввели команду "+ command + "! \n"+" Вы не являетесь фанатом ХК Торпедо");
            }
        }
    }
    //главный метод
    public static  void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите любимую хоккейную команду");
        String command = scanner.nextLine();
//обработчик
        try{
            TorpedoChecker.checkCommand(command);
            System.out.println("Вы являетесь фанатом Торпедо!");
        }catch (FanTorpedoException e ){
            System.out.println(e.getMessage());
        }
    }
}
