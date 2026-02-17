000100*& DOS 01
000200*01  AHF-INDEX-RETURN-AREA.
000300*================================================================*
000400*               E + S   M O D I F I C A T I O N S                *
000500*=================================================================
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* PP0810  Z002047 12/07 THIS COPYBOOK IS CREATED USING THE       * PP0810
000900*                       LINKAGE SECTION OF SERVICE LAYER         * PP0810
001000*                       MODULE OTIOHA1                           * PP0810
001100*                                                                *
      * MOD008   V132  5/04  ADD STATE CODE                            * MOD008
      * MOD032 CT04584 7/04  EXPAND ACCOUNT NUMBER TO 20 BYTES         * MOD032
F55964* 55964  CNO4ZK  2022  DSS-F CYCLE CONSOLIDATION                 *
001200*=================================================================
001300     03  AHF-HEADER.
001400         05  NUMBER-OF-OCCURRENCES          PIC 999.
001500         05  MORE-OCCURS-INDICATOR          PIC X.
001600             88  MORE-OCCURRENCES-EXIST     VALUE 'Y'.
001700             88  NO-MORE-OCCURRENCES-EXIST  VALUE 'N'.
001800         05  NEXT-KEY                       PIC X(100).
001900     03  AHF-OCCURS-DATA OCCURS 50 TIMES.
002000         05 COMPANY-CODE                PIC X(3).
002100         05 AGENT-ID                    PIC X(10).
002200         05 POLICY-NUMBER               PIC X(15).
002300         05 POLICY-FILE-CODE            PIC S9(5) COMP-3.
002400         05 AGENT-FILE-CODE             PIC S9(9) COMP-3.
002500         05 TRANS-ID                    PIC X(4).
002600         05 REVERSAL-CODE               PIC X.
002700         05 REVERSAL-DATE               PIC 9(8).
002800         05 EFFECTIVE-DATE              PIC 9(8).
002900         05 PROCESS-DATE                PIC 9(8).
003000         05 PAID-AGENT-LEVEL            PIC 99.
003100         05 COVERAGE-SEQ-NO             PIC XX.
003200         05 REGION-CODE                 PIC X(2).
003300         05 PRODUCER-GRP-CODE           PIC XX.
003400         05 PAY-INDICATOR               PIC X.
003500         05 UNDO-REDO-IND               PIC X.
003600         05 WRITING-AGENT-ID            PIC X(10).
003700         05 WRITING-AGENT-PROF          PIC X(03).
003800         05 AGENT-NUMBER-EARN           PIC X(13).
003900         05 PAY-DESC-CODE               PIC XX.
004000         05 ADVANCE-PLAN-CODE           PIC X(6).
004100         05 AGENCY-NUMBER               PIC X(06).
004200         05 COVERAGE-PLAN-CODE          PIC X(6).
004300         05 BASIS-AMOUNT                PIC S9(9)V99 COMP-3.
004400         05 ORIG-TRX-CODE               PIC X(4).
004500         05 DURATION                    PIC 99.
004600         05 RETAINED-AMT-OFF            PIC S9(9)V99 COMP-3.
004700         05 COMM-CALC-RULE              PIC X.
004800         05 COMM-PERCENT-SPL            PIC S9(3)V99 COMP-3.
004900         05 PROFILE-SELECT              PIC X(3).
005000         05 COMMISSION-SOURCE           PIC X.
005100         05 COMMISSION-METHOD           PIC X.
005200         05 PCT-PAID                    PIC S9(3)V99 COMP-3.
005300         05 NUM-MONTHS-PAID             PIC 999.
005400         05 PCT-MON-USE-CODE            PIC X.
005500         05 PREMIUM-AMOUNT              PIC S9(9)V99 COMP-3.
005600         05 PAYMENT-SOURCE              PIC XX.
005700         05 COMM-RATE                   PIC S9(6)V9(5) COMP-3.
005800         05 ENTRY-DEF-CODE              PIC X.
005900         05 AMOUNT-PAID                 PIC S9(9)V99 COMP-3.
006000         05 REVERT-CODE                 PIC X.
006100         05 PAYMENT-ACCOUNT             PIC XX.
006200         05 PAID-AGT-ROLE-CODE          PIC X(2).
006300         05 PAID-AGENT-PROFILE          PIC X(3).
006400         05 PAY-SUB-AGENT               PIC X(13).
006500         05 OLD-AGENT-ID                PIC X(10).
006600         05 OLD-AGENT-PROFILE           PIC X(03).
006700         05 PAY-SUB-LEVEL               PIC 99.
006800         05 REFERRAL-FEE-IND            PIC X(1).
006900         05 HOLD-CODE                   PIC X(1).
007000         05 RECOUPMENT-DATE             PIC X(08).
007100         05 SURR-COMMISSIONS            PIC S9(9)V99 COMP-3.
007200         05 ACCTG-GEN-IND               PIC X.
007300         05 DEDUCT-OCCURRENCE           PIC 99.
007400         05 MISC-DESCRIPTION            PIC X(40).
      *** CSC *** 07/21/2004 ************************ START ***********  MOD032
007500*        05 ACCOUNT-NUMBER              PIC X(11).                 MOD032
               05 ACCOUNT-NUMBER              PIC X(20).                 MOD032
      *** CSC *** 07/21/2004 ************************ END   ***********  MOD032
007600         05 CHECK-DATE                  PIC 9(8).
007700         05 CHECK-NUMBER                PIC 9(6).
007800         05 DEBIT-CREDIT-CODE           PIC X.
007900         05 INITIAL-ADVANCE-AMT         PIC 9(9)V99 COMP-3.
008000         05 OFFSET-RECOUP-TOTAL         PIC 9(9)V99 COMP-3.
008100         05 SCHED-RECOUP-DATE           PIC X(8).
008200         05 ADVANCE-TO-DATE             PIC X(8).
008300         05 ADVANCE-EFF-DATE            PIC X(8).
008400         05 EXP-ALL-CALC-RULE           PIC X.
008500         05 FUND-NUMBER                 PIC X(03).
008600         05 PRODUCTION-PCT-SPL          PIC S9(3)V99 COMP-3.
008700         05 ABC-VALUATION-MTHOD         PIC X.
008800         05 PAYMENT-FILE-CODE           PIC S9(5)    COMP-3.
008900         05 PAYMENT-EFF-DATE            PIC X(8).
009000         05 TRADE-PART-ID-NUM           PIC X(20).
009100         05 CLEARINGHOUSE-NAME          PIC X(30).
009200         05 TRADE-PART-CTL-NUM          PIC X(30).
009300         05 CLEARINGHSE-CTL-NUM         PIC X(30).
009400         05 DISTR-CUST-ACCT-NUM         PIC X(30).
009500         05 DISTR-TRX-ID-NUM            PIC X(30).
009600         05 APPLICATION-CTL-NUM         PIC X(20).
009700         05 PLAN-EFFECTIVE-DATE         PIC 9(08).
009800         05 UNDER-ACCEPT-DATE           PIC 9(08).
009900         05 PLAN-NAME                   PIC X(80).
010000         05 PLAN-STATE-CODE             PIC X(03).
010100         05 COMM-OPTION-CODE            PIC X(04).
010200         05 BANDED-TOT-PREM             PIC S9(9)V99 COMP-3.
010300         05 ADMN-CLASS-CODE             PIC X(02).
010400         05 ADMN-POST-NUMBER            PIC X(12).
010500         05 REGION-NUMBER               PIC X(05).
010600         05 WACC-INDICATOR              PIC X(01).
010700         05 CONTRACT-TYPE               PIC X(06).
010800         05 BILLING-INDICATOR           PIC X(1).
010900         05 BILLING-CLIENT-NUM          PIC X(15).
011000         05 FICA-IND                    PIC X.
011100         05 TRANSL-NUMBER               PIC X(10).
011200         05 PLAN-ID                     PIC X(15).
011300         05 PLAN-FIRST-PREM-DT          PIC 9(08).
011400         05 TEN35-IND                   PIC X.
011500         05 PRODUCT-TYPE                PIC X(10).
011600         05 POSITION-TYPE-IND           PIC X(2).
011700         05 RECORD-TYPE                 PIC X.
011800         05 DETAIL-COMP-ELEMENT         PIC X(6).
011900         05 DETAIL-COMP-ELEMENT-SHRT-DESC
012000                                        PIC X(6).
012100         05 VESTING-PERCENT             PIC S9(08)V9(03) COMP-3.
012200         05 RECEIVER-ID                 PIC X(10).
012300         05 ASSIGNEE-TAX-ID             PIC X(16).
012400         05 DECREASE-TAX-INC            PIC X.
012500         05 CONTRA-PREMIUM-IND          PIC X.
012600         05 COMM-RTE-VAR-CDE-A          PIC X(2).
012700         05 COMM-RTE-VAR-CDE-B          PIC X(2).
012800         05 COMM-RTE-VAR-CDE-C          PIC X(2).
      ****  MOD008  ****  V132 ************** START ******************** MOD008
               05 ISSUE-STATE                 PIC X(03).                 MOD008
      ****  MOD008  ****  V132 ************** END   ******************** MOD008
F55964         05 NSF-INDICATOR               PIC X(01).                 MOD008
