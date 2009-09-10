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

i=2
while [ $i -le $# ] ; do
    x=${array[$i]}
    j=$((i-1))
    echo -e "\ni=$i; x=$x ; j=$j"
    while [ $j -gt 0 ] ; do
	if [ "$x" -lt "${array[$j]}" ] ; then
	    echo "array[$((j+1))]=array[$j]"
	    array[$((j+1))]=${array[$j]}
	    j=$((j-1))
	    echo "j=$j"
	else
	    break
	fi
    done
    array[$((j+1))]=$x
    i=$((i+1))

    k=1
    echo -n "Array = [ "
    while [ $k -le $# ] ; do
	echo -n "${array[$k]} "
	k=$((k+1))
    done
    echo "]"

done

