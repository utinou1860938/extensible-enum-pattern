package com.example.demo.enums;

import com.example.demo.enums.config.ExposedOptions;

/**
 * 申請の承認ステータスを表すEnum。
 * <p>
 *     このEnumは、申請の状態を管理するために使用されます。
 *     例えば、申請がまだ処理されていない状態を表す
 *     PENDING、申請が承認された状態を表すAPPROVED、申請が拒否された状態を表すREJECTEDなどがあります。
 * </p>
 */
@ExposedOptions
public enum ApprovalStatus {
    PENDING,
    APPROVED,
    REJECTED
}
