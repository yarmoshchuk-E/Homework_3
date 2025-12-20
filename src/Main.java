//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //задача_1;
        System.out.println("Задача_1");
        int twix=654300;
        byte bounty=11;
        short snickers=777;
        long mars=9876543210L;
        float rafaello=12.345f;
        double cake=1.23456789;
        System.out.println("Значение переменной twix с типом int равно "+ twix);
        System.out.println("Значение переменной bounty с типом byte равно "+ bounty);
        System.out.println("Значение переменной snickers с типом short равно "+ snickers);
        System.out.println("Значение переменной mars с типом long равно "+ mars);
        System.out.println("Значение переменной rafaello с типом float равно "+ rafaello);
        System.out.println("Значение переменной cake с типом double равно "+ cake+"\n");

        //задача_2;
        System.out.println("Задача_2");
        float cat=27.12f;
        long dog=987678965549L;
        float tiger=2.786f;
        short monkey=569;
        short rabbit=-159;
        int fox=27897;
        byte mouse=67;
        System.out.print(cat+"\n"+dog+"\n"+tiger+"\n"+monkey+"\n"+rabbit+"\n"+fox+"\n"+mouse+"\n"+"\n");

        //задача_3;
        System.out.println("Задача_3");
        byte class1=23, class2=27, class3=30;
        int sumPaper=480, sumPupil=class1+class2+class3;
        System.out.print("На каждого ученика рассчитано "+sumPaper/sumPupil+" листов бумаги."+"\n"+"\n");

        //задача_4;
        System.out.println("Задача_4");
        //находим количество бутылок, произведенных за минуту
        int doneInMinute=16/2;
        //находим количество бутылок, произведенных за указанные промежутки времени
        int doneInMinute_1=doneInMinute*20, doneInMinute_2=doneInMinute*60*24, doneInMinute_3=doneInMinute_2*3,doneInMinute_4=doneInMinute_2*30;
        System.out.println("За 20 минут машина произвела "+doneInMinute_1+" штук бутылок.");
        System.out.println("За сутки машина произвела "+doneInMinute_2+" штук бутылок.");
        System.out.println("За 3 суток машина произвела "+doneInMinute_3+" штук бутылок.");
        System.out.println("За месяц машина произвела "+doneInMinute_4+" штук бутылок."+"\n");

        //задача_5;
        System.out.println("Задача_5");
        byte needForClass=2+4;
        int classRooms=120/needForClass;
        System.out.println("В школе, где "+classRooms+" классов, нужно "+classRooms*2+" банок белой краски и "+classRooms*4+" банок коричневой краски."+"\n");

        //задача_6;
        System.out.println("Задача_6");
        int massBanana=5*80, massMilk=200/100*105, massIceCream=2*100, massEgg=4*70;
        int breakfastInGram=massBanana+massMilk+massIceCream+massEgg;
        float breakfastInKilogram=breakfastInGram/1000f;
        System.out.println("Вес спортзавтрака в граммах равен "+breakfastInGram+" грамм.");
        System.out.println("Вес спортзавтрака в киллограммах равен "+breakfastInKilogram+" кг."+"\n");

        //задача_7;
        System.out.println("Задача_7");
        int minTimeWeightLoss=7*1000/500, maxTimeWeightLoss=7*1000/250, middleTimeWeightLoss=(minTimeWeightLoss+maxTimeWeightLoss)/2;
        System.out.println("Кратчайший срок похудения спортсмена "+minTimeWeightLoss+" дней.");
        System.out.println("Самый длительный срок похудения спортсмена "+maxTimeWeightLoss+" дней.");
        System.out.println("В среднем для похудения спортсмену потребуется "+middleTimeWeightLoss+" день."+"\n");

        //задача_8;
        System.out.println("Задача_8");
        //для решения использую переменную float, т.к. для выражения заработной платы необходимо не более трёх знаков после запятой;
        float mashaSalary=67760f, denisSalary=83690f, kristinaSalary=76230f;
        System.out.println("Маша теперь получает "+(mashaSalary*0.1+mashaSalary)+" рублей. Годовой доход вырос на "+(mashaSalary*0.1*12)+" рублей.");
        System.out.println("Денис теперь получает "+(denisSalary*0.1+denisSalary)+" рублей. Годовой доход вырос на "+(denisSalary*0.1*12)+" рублей.");
        System.out.println("Кристина теперь получает "+(kristinaSalary*0.1+kristinaSalary)+" рублей. Годовой доход вырос на "+(kristinaSalary*0.1*12)+" рублей."+"\n");

        System.out.println("Всем спасибо! Все свободны!");


    }
}