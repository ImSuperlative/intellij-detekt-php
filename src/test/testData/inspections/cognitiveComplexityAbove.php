<?php
// Threshold: 5
// if (+1) > for (+1 +1 nesting) > if (+1 +2 nesting) = 6
function <warning descr="Cognitive complexity is 6 (threshold: 5)">deeplyNested</warning>($items, $flag): void
{
    if ($flag) {
        foreach ($items as $item) {
            if ($item > 0) {
                echo $item;
            }
        }
    }
}
