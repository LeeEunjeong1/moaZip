package com.moazip.feature.budget

import com.moazip.core.model.BudgetAllocation
import com.moazip.core.model.MemberBudget
import com.moazip.core.model.MonthlyBudgetPlan
import com.moazip.feature.budget.contract.BudgetAllocationUiModel
import com.moazip.feature.budget.contract.MemberBudgetUiModel
import com.moazip.feature.budget.contract.MonthlyBudgetState
import java.time.YearMonth

internal fun MonthlyBudgetPlan.toUiState(
    targetMonthId: String = monthId,
    isCopiedFromPreviousMonth: Boolean = false,
) = MonthlyBudgetState(
    monthId = targetMonthId,
    monthLabel = targetMonthId,
    members = members.map { member ->
        MemberBudgetUiModel(
            member.name,
            member.income,
            member.budgetAllocations.map { BudgetAllocationUiModel(it.name, it.amount) },
            member.savings.map { BudgetAllocationUiModel(it.name, it.amount) },
        )
    },
    jointAllocations = jointAllocations.map { BudgetAllocationUiModel(it.name, it.amount) },
    jointSavings = jointSavings.map { BudgetAllocationUiModel(it.name, it.amount) },
    isCopiedFromPreviousMonth = isCopiedFromPreviousMonth,
)

internal fun MonthlyBudgetState.toModel() = MonthlyBudgetPlan(
    monthId = monthId,
    members = members.map { member ->
        MemberBudget(
            member.name,
            member.income,
            member.budgetAllocations.map { BudgetAllocation(it.name, it.amount) },
            member.savings.map { BudgetAllocation(it.name, it.amount) },
        )
    },
    jointAllocations = jointAllocations.map { BudgetAllocation(it.name, it.amount) },
    jointSavings = jointSavings.map { BudgetAllocation(it.name, it.amount) },
)

internal fun defaultBudgetState(month: YearMonth = YearMonth.now()) = MonthlyBudgetState(
    monthId = month.toString(),
    monthLabel = month.toString(),
    members = listOf(
        MemberBudgetUiModel("구성원 1", 3_000_000,
            listOf(BudgetAllocationUiModel("생활비", 500_000), BudgetAllocationUiModel("교통비 · 식비", 300_000)),
            listOf(BudgetAllocationUiModel("예금", 200_000), BudgetAllocationUiModel("적금", 300_000))),
        MemberBudgetUiModel("구성원 2", 3_000_000,
            listOf(BudgetAllocationUiModel("주거비", 500_000), BudgetAllocationUiModel("교통비 · 식비", 300_000)),
            listOf(BudgetAllocationUiModel("예금", 200_000), BudgetAllocationUiModel("적금", 300_000))),
    ),
    jointAllocations = listOf(BudgetAllocationUiModel("경조사비", 100_000), BudgetAllocationUiModel("비정기 지출 예산", 100_000)),
    jointSavings = emptyList(),
)
