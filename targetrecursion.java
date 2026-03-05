public class targetrecursion {

    static boolean search(int[] a,int target,int n,int idx){
        // base case
        if(idx >= n){
            return false;
        }

        // self work
        if(a[idx] == target) return true;

        // recursive work
        if(search(a,target,n,idx+1)){
            return true;
        }else{
            return false;
        }
    }

    public static void main(String[] args) {
        int[] arr = {1,2,4,6};
        int target = 74;

        if(search(arr,target,arr.length,0)){
            System.out.println("yes");
        }else{
            System.out.println("no");
        }
    }
}
