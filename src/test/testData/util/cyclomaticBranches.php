<?php
// Expected cyclomatic complexity: 6
// base(1) + if(1) + elseif(1) + for(1) + catch(1) + case(1)
function manyBranches($a, $b): int
{
    if ($a) {
        echo 'a';
    } elseif ($b) {
        echo 'b';
    }

    for ($i = 0; $i < 10; $i++) {
        echo $i;
    }

    try {
        echo 'try';
    } catch (\Exception $e) {
        echo 'catch';
    }

    switch ($a) {
        case 1:
            return 1;
    }

    return 0;
}