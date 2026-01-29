/*
    Lecture note example - Random!!
*/

class LectureRandom{
    public static void main(String args[]) {
        System.out.println(Math.random() *5);
        System.out.println(Math.random() *5 +15);
        System.out.println(Math.random() * (6767 - 1024) +1024);
        System.out.println((int)(Math.random() * (42-(-13)) + (-13)));
        int low = (int)(Math.random()*(55-30) + 30);
        int high = (int)(Math.random()*(105-80) + 80);
        int ans = (int)(Math.random()*(high+low) +low );
        System.out.println((int)(Math.random() * (55-30) + 30 * (105-80) + 80 ));
       
        // Your Code Goes here!
	}
}
