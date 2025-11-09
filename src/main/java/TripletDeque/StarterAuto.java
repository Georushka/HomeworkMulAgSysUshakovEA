package TripletDeque;

public class StarterAuto {
    public static void main(String[] args) {
//        System.out.println("Hi!");
//        String inner;
//        System.out.println("Первый элемент");
//        inner = "1";
//        TripletDeque<String> myTripleDeque = new TripletDeque<String>(inner);
//        String[] input = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12", "13", "14", "15", "16"};
//        String[] inputOrder = {"1", "2", "1", "2", "1",
//                "1", "2", "1", "1", "2",
//                "1", "2", "1", "1", "2"
//        };
//        for (int i = 0; i < input.length; i++) {
//            System.out.println("Добавляется элемент " + input[i]);
//            String chose = inputOrder[i];
//            //String chose = Integer.toString((int) (1+ 1.5*Math.random()));
//            switch (chose) {
//                case "1":
//                    System.out.println("Элемент добавляется слева");
//                    myTripleDeque.addFirst(input[i]);
//                    break;
//                case "2":
//                    System.out.println("Элемент добавляется справа");
//                    myTripleDeque.addLast(input[i]);
//                    break;
//            }
//            System.out.println(myTripleDeque);
//        }
        TripletDeque<String> tQueue = new TripletDeque<String>();
        System.out.println(tQueue.size());
        System.out.println(tQueue);
        for (int i=0; i < 15 ;i++){
            tQueue.addFirst("n_"+i);
        }
        System.out.println(tQueue);
//
//        System.out.println(tQueue.contains("n_3"));
//        System.out.println(tQueue.remove("n_3"));
//        System.out.println(tQueue);
//        System.out.println(tQueue.contains("n_3"));
//        System.out.println(tQueue.remove("n_3"));

//        tQueue.remove("5");
//        tQueue.remove("6");
//        tQueue.remove("7");
//        tQueue.remove("8");
//        tQueue.remove("9");

        tQueue.remove(6);
        System.out.println(tQueue);
        tQueue.remove(6);
        System.out.println(tQueue);
        tQueue.remove(6);
        tQueue.remove(6);
        tQueue.remove(6);

        System.out.println(tQueue);

    }

}
