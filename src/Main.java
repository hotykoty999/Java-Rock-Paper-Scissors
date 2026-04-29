import java.util.Scanner;
public class Main{
    public static void main(String[]args){
        rockPaperScissors();
    }
    public static void rockPaperScissors(){
        Scanner scanner = new Scanner(System.in);
        boolean isOn=true;
        int userCount=0;
        int computerCount=0;
        System.out.println("Игра в камень,ножницы,бумага счёт идёт до трёх побед: \n");
        while(isOn){
            boolean isCorrectChoice=false;
            int num=0;
            Choice userChoice=Choice.NONE;
            Choice computerChoice=Choice.NONE;
            while(!isCorrectChoice){
            System.out.println("Сделайте выбор: \n1.Камень \n2.Ножницы \n3.Бумага");
            num=scanner.nextInt();
            scanner.nextLine();
            if(num==1){
                userChoice=Choice.ROCK;
                isCorrectChoice=true;
            }else if(num==2){
                userChoice=Choice.SCISSORS;
                isCorrectChoice=true;
            }else if(num==3){
                userChoice=Choice.PAPER;
                isCorrectChoice=true;
            }else{
                System.out.println("Некорректный ввод!Попробуйте ещё раз!");
            }
            }
            int computerNum=(int)(Math.random()*3);
            if(computerNum==0){
                computerChoice=Choice.ROCK;
            }else if(computerNum==1){
                computerChoice=Choice.SCISSORS;
            }else if(computerNum==2){
                computerChoice=Choice.PAPER;
            }
            if(userChoice==computerChoice){
                System.out.println("Ничья!Вы выбрали: "+userChoice.message+" Компьютер выбрал: "+computerChoice.message);
                System.out.println("Счёт "+userCount+":"+computerCount);
            }else if(userChoice==Choice.ROCK&&computerChoice==Choice.PAPER){
                computerCount++;
                System.out.println("Поражение!Вы выбрали: "+userChoice.message+" Компьютер выбрал: "+computerChoice.message);
                System.out.println("Счёт "+userCount+":"+computerCount);
            }else if(userChoice==Choice.ROCK&&computerChoice==Choice.SCISSORS){
                userCount++;
                System.out.println("Победа!Вы выбрали: "+userChoice.message+" Компьютер выбрал: "+computerChoice.message);
                System.out.println("Счёт "+userCount+":"+computerCount);
            }else if(userChoice==Choice.PAPER&&computerChoice==Choice.ROCK){
                userCount++;
                System.out.println("Победа!Вы выбрали: "+userChoice.message+" Компьютер выбрал: "+computerChoice.message);
                System.out.println("Счёт "+userCount+":"+computerCount);
            }else if(userChoice==Choice.PAPER&&computerChoice==Choice.SCISSORS){
                computerCount++;
                System.out.println("Поражение!Вы выбрали: "+userChoice.message+" Компьютер выбрал: "+computerChoice.message);
                System.out.println("Счёт "+userCount+":"+computerCount);
            }else if(userChoice==Choice.SCISSORS&&computerChoice==Choice.ROCK){
                computerCount++;
                System.out.println("Поражение!Вы выбрали: "+userChoice.message+" Компьютер выбрал: "+computerChoice.message);
                System.out.println("Счёт "+userCount+":"+computerCount);
            }else if(userChoice==Choice.SCISSORS&&computerChoice==Choice.PAPER){
                userCount++;
                System.out.println("Победа!Вы выбрали: "+userChoice.message+" Компьютер выбрал: "+computerChoice.message);
                System.out.println("Счёт "+userCount+":"+computerCount);
            }
                if(userCount==3){
                    System.out.println("Вы победили!Счёт "+userCount+":"+computerCount);
                    isOn=false;
                }else if(computerCount==3) {
                    System.out.println("Вы проиграли!Счёт " + userCount + ":" + computerCount);
                    isOn = false;
                }
        }

    }
    enum Choice{
        ROCK("камень"),
        PAPER("бумага"),
        SCISSORS("ножницы"),
        NONE;

        private final String message;
        Choice(){
            message=" ";
        }
        Choice(String message){
            this.message=message;
        }
    }
}