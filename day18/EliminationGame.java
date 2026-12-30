class EliminationGame {
    // O(logn) since there are 2 types of traversals divide each by 2, can't predict when base condition satisfies
    public int lastRemaining(int n) {
        if(n==1) return 1;
        return 2*(1+n/2-lastRemaining(n/2));
    }
}