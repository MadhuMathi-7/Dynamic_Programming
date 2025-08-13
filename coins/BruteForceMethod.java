//High complexity  O(m power v)----->m is coin,v is value
//To memorization and tabulization------->O(mv)
package coins;

public class BruteForceMethod {
    public static int minCoin(int v,int[] coins) {
    	if(v==0) return 0;
    	int res=Integer.MAX_VALUE;
    	for(int coin:coins) {
    		if(coin<=v) {
    			int subRes=minCoin(v-coin,coins);
    			if(subRes !=Integer.MAX_VALUE) {
    				res=Math.min(res, subRes+1);
    			}
    		}
    	}
    	return res;
    }
	public static void main(String[] args) {
	    int[] coins= {9,6,5,1};
	    int v=56;
	    System.out.println(minCoin(v,coins));

	}

}
