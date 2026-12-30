package methods.level3;

public class FootballTeamHeights {
    public static int[] generateRandomHeights(int size, int min, int max) {
        int[] heights = new int[size];
        for (int i = 0; i < heights.length; i++) {
            heights[i] = (int) (Math.random() * (max - min + 1)) + min;
        }
        return heights;
    }

    public static int findSum(int[] heights) {
        int sum = 0;
        for (int i = 0; i < heights.length; i++) {
            sum += heights[i];
        }
        return sum;
    }

    public static double findMean(int[] heights) {
        return (double) findSum(heights) / heights.length;
    }

    public static int findShortest(int[] heights) {
        int shortest = heights[0];
        for (int i = 1; i < heights.length; i++) {
            if (heights[i] < shortest) {
                shortest = heights[i];
            }
        }
        return shortest;
    }

    public static int findTallest(int[] heights) {
        int tallest = heights[0];
        for (int i = 1; i < heights.length; i++) {
            if (heights[i] > tallest) {
                tallest = heights[i];
            }
        }
        return tallest;
    }

    public static void main(String[] args) {
        int[] heights = generateRandomHeights(11, 150, 250);

        System.out.print("Player heights (cm): ");
        for (int i = 0; i < heights.length; i++) {
            System.out.print(heights[i] + " ");
        }
        System.out.println();

        System.out.println("Sum of heights: " + findSum(heights) + " cm");
        System.out.println("Mean height: " + findMean(heights) + " cm");
        System.out.println("Shortest height: " + findShortest(heights) + " cm");
        System.out.println("Tallest height: " + findTallest(heights) + " cm");
    }
}