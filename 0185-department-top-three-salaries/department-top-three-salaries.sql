# Write your MySQL query statement below
with temp as(
    select d.name as Department,
    e.name as Employee,
    e.salary as salary,
    dense_rank() over(
        partition by d.name
        order by e.salary desc
    ) as ranking
    from Employee e
    left join Department d
    on e.departmentId = d.id
)
select Department, Employee, Salary
from temp
where Ranking <= 3;
