# Write your MySQL query statement be
update salary set sex = 
case
    when sex ='m' then 'f'
    else 'm'
end;
