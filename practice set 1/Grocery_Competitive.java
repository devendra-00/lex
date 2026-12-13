class Grocery_Competitive{
    public static void main(String[] args) {
        String[] items = { "Butter", "Vinegar", "Oats", "Orange" };
        int[] itemPrice = { 100, 50, 50, 30 };

        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) {
            scanner.close();
            return;
        }

        int size = scanner.nextInt();
        String[] purItems = new String[size];
        int[] purQty = new int[size];

        for (int i = 0; i < size; i++) {
            purItems[i] = scanner.next();
        }
        for (int i = 0; i < size; i++) {
            purQty[i] = scanner.nextInt();
        }
        scanner.close();

        int finalAmount = 0;

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < items.length; j++) {
                if (purItems[i].equalsIgnoreCase(items[j])) {
                    finalAmount += purQty[i] * itemPrice[j];
                    break;
                }
            }
        }

        System.out.println(finalAmount);
    }
}