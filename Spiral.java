import java.util.Scanner;
class spiral{
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the spiral matrix size n: ");
        int n = scanner.nextInt();
        scanner.close();
        int width = String.valueOf(n * n).length();
        int f = (int)Math.round(n/2.0);
        for (int i=0; i<f; i++) {
            if (i==0) {
		        for (int g=1; g<=n; g++) {
			        System.out.print(String.format("%-"+width+"d ", g));
                }
                System.out.println();
            } else {
                for (int x=1; x<=i-1; x++) {
                    	System.out.print(String.format("%-"+width+"d ", 3*n+2*(x-1)*n+(x-1)*2+((n-3-2*(x-1))-1)*(1+(x-1)*2)-(i-x)));
                }
                System.out.print(String.format("%-"+width+"d ", 3*n+2*(i-1)*n+(i-1)*2+((n-3-2*(i-1))-1)*(1+(i-1)*2)));
                for (int y=1; y<=(n-2-(i-1)*2); y++) {
                    	System.out.print(String.format("%-"+width+"d ", 3*n+2*(i-1)*n+(i-1)*2+((n-3-2*(i-1))-1)*(1+(i-1)*2)+y));
                }
                for (int z=1; z<=i-1; z++) {
			        int u = n-1+(z-1)-2*(i-1-z);
                	System.out.print(String.format("%-"+width+"d ", 3*n+2*((i-1-(z-1))-1)*n+((i-1-(z-1))-1)*2+((n-3-2*((i-1-(z-1))-1))-1)*(1+((i-1-(z-1))-1)*2)+u));
                }
                System.out.print(String.format("%-"+width+"d", n+i));
                System.out.println();
            }
        }
        for (int i=0; i<n-f; i++) {
            if (i==n-f-1) {
                for (int j=2*n+(n-2); j>=2*n; j--) {
			        System.out.print(String.format("%-"+width+"d ", j));
                }
                System.out.print(String.format("%-"+width+"d", 2*n-1));
                System.out.println();
            } else {
		        for (int j=1; j<=n-f-i; j++) {
			        System.out.print(String.format("%-"+width+"d ", 3*n+2*(j-1)*n+(j-1)*2+((n-3-2*(j-1))-1)*(1+(j-1)*2)-(f-1)+(j-1)-i));
                }
                for (int j=1; j<=(n-((n-f-(i+2))+(n-f-i))-1); j++) {
			        if (n%2 == 0) {
				        System.out.print(String.format("%-"+width+"d ", 3*n+2*((n-f-i)-1)*n+((n-f-i)-1)*2+((n-3-2*((n-f-i)-1))-1)*(1+((n-f-i)-1)*2)-2*(i+1)-j+2));
                    } else {
                        System.out.print(String.format("%-"+width+"d ", 3*n+2*((n-f-i)-1)*n+((n-f-i)-1)*2+((n-3-2*((n-f-i)-1))-1)*(1+((n-f-i)-1)*2)-2*(i+1)-j+1));
                    }
                }
                for (int j=1; j<=(n-f-(i+2)); j++) {
			        int z = (n-f-(i+2))-j;
                    System.out.print(String.format("%-"+width+"d ", 3*n+2*((n-f-(i+2))-j)*n+((n-f-(i+2))-j)*2+((n-3-2*((n-f-(i+2))-j))-1)*(1+((n-f-(i+2))-j)*2)+n-2*(z+1)+n-(z+2)-(n-(f+i+1))));
                }
                System.out.print(String.format("%-"+width+"d", n+f+i));
                System.out.println();
            }
        }
    }
}