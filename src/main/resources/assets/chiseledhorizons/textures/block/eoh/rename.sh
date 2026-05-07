#!/bin/sh

tiers[0]=crude
tiers[1]=primitive
tiers[2]=stable
tiers[3]=advanced
tiers[4]=superb
tiers[5]=exotic
tiers[6]=perfect
tiers[7]=tipler
tiers[8]=gallifreyan



for i in {0..8}
do
	mv EM_FIELD_$i.png ${tiers[i]}_time_dilation_field_generator.png
	mv EM_FIELD_$i.png.mcmeta ${tiers[i]}_time_dilation_field_generator.png.mcmeta
done
