<?php

// ⚠ Cognitive complexity is 12 (threshold: 8)
function calculateDiscount(User $user, Cart $cart): float
{
    $discount = 0;

    if ($user->isPremium()) { // +1
        if ($cart->getTotal() > 100) { // +1, +1 nesting
            if ($cart->hasPromoCode()) { // +1, +2 nesting
                $discount = 0.25;
            } else { // +1
                $discount = 0.15;
            }
        } else { // +1
            $discount = 0.05;
        }
    } else { // +1
        if ($cart->getTotal() > 200 // +1, +1 nesting
            && $cart->getItemCount() > 5) { // +1
            $discount = 0.10;
        }
    }

    return $discount;
}
