package coins;

public class Memorization {
	public static int minCoin(int v,int[] coins,int[] dp) {
		if(v==0)   return 0;
		if(dp[v]!=-1)   return dp[v];
		int res=Integer.MAX_VALUE;
		for(int coin:coins) {
			if(coin<=v) {
				int subRes=minCoin(v-coin,coins,dp);
				if(subRes != Integer.MAX_VALUE) {
				     res=Math.min(res, subRes+1);	
				
				}
			}
		}
		dp[v]=res;
		return dp[v];
	}
	

}
