package gla.com.Java_Method_Level_03;

public class FootballTeamHeights {

    public int findSum(int[] heights) {
        int sum = 0;
        for (int h : heights) {
            sum += h;
        }
        return sum;
    }

    public double findMean(int[] heights) {
        int sum = findSum(heights);
        return (double) sum / heights.length;
    }

    public int findShortest(int[] heights) {
        int min = heights[0];
        for (int h : heights) {
            min = Math.min(min, h);
        }
        return min;
    }

    public int findTallest(int[] heights) {
        int max = heights[0];
        for (int h : heights) {
            max = Math.max(max, h);
        }
        return max;
    }

    public static void main(String[] args) {

        int[] heights = new int[11];


        for (int i = 0; i < heights.length; i++) {
            heights[i] = (int)(Math.random() * 101) + 150;
        }

        FootballTeamHeights obj = new FootballTeamHeights();


        System.out.println("Player Heights (cm):");
        for (int h : heights) {
            System.out.print(h + " ");
        }

        System.out.println("\n");


        int sum = obj.findSum(heights);
        double mean = obj.findMean(heights);
        int shortest = obj.findShortest(heights);
        int tallest = obj.findTallest(heights);


        System.out.println("Sum of Heights: " + sum);
        System.out.println("Mean Height: " + mean);
        System.out.println("Shortest Height: " + shortest);
        System.out.println("Tallest Height: " + tallest);
    }
}