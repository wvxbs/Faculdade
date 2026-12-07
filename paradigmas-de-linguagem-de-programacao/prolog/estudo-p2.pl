l0([a, b, c, a, b, c, a, y, y, y, d, a, d, x, x, x, b]).
l1([a, b, c, a, b, c, a]).

divide([], [], []).
divide([A], [A], []).

divide([A, B | L], [A | L1], [B | L2]):-
    divide(L, L1, L2).

intercala([], L, L).
intercala(L, [], L).

intercala([A | L1], [B | L2], [A | R]) :-
    A @=< B,
    intercala(L1, [B | L2], R).

intercala([A | L1], [B | L2], [B | R]):-
    A @> B,
    intercala([A | L1], L2, R).

mergesort([], []).
mergesort([A], [A]).

mergesort(L, R):-
    divide(L, L1, L2),
    mergesort(L1, R1),
    mergesort(L2, R2),
    intercala(R1, R2, R).


combina(_, [], []).
combina(E, [B | Bs], [(E, B) | R]) :-
    combina(E, Bs, R).

lxl([], _, []).
lxl([A|As], L2, R):-
    combina(A, L2, R1),
    lxl(As, L2, R2),
    append(R1, R2, R).

qs([], []).
qs([A], [A]).

qs([P|L], R):-
    partit()