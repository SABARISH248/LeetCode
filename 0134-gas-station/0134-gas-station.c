int canCompleteCircuit(int* gas, int gasSize, int* cost, int costSize) {
    int total=0,ans=0,remainingGas=0;
    for(int i=0;i<gasSize;i++){
        total+=gas[i]-cost[i];
        remainingGas=remainingGas+gas[i]-cost[i];
        if(remainingGas<0){
            ans=i+1;
            remainingGas=0;
        }
    }
    return total < 0?-1:ans;
}