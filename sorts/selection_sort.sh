#!/bin/bash

clear
list=$*

#Convert input args to array
i=1
for val in $list; do
    array[$i]=$val
    i=$((i+1))
done

k=1
echo -n "Array = [ "
while [ $k -le $# ] ; do
    echo -n "${array[$k]} "
    k=$((k+1))
done
echo "]"

i=1
n=$#

n_minus_one=$((n-1))
while [ $i -le $n_minus_one ] ; do
    minj=$i
    minx=${array[$i]}
    echo "minj=$minj; minx=$minx"
    j=$((i+1))
    while [ $j -le $n ] ; do
	if [ ${array[$j]} -le $minx ] ; then
	    minj=$j
	    minx=${array[$j]}
	fi
	j=$((j+1))
	echo "j=$j"
    done
    echo "minj=$minj; minx=$minx"
    array[$minj]=${array[$i]}
    array[$i]=$minx
    i=$((i+1))
    k=1
    echo -n "Array = [ "
    while [ $k -le $# ] ; do
	echo -n "${array[$k]} "
	k=$((k+1))
    done
    echo "]"

done
