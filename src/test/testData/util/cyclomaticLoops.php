<?php
// Expected cyclomatic complexity: 4
// base(1) + while(1) + do-while(1) + foreach(1)
function allLoops($items): void
{
    while (true) {
        break;
    }

    do {
        break;
    } while (true);

    foreach ($items as $item) {
        echo $item;
    }
}