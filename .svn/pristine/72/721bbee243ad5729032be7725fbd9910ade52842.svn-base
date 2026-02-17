000100*& DOS 01
000200*01  AGENT-POLICY-COMMISSION-ADJUSTMENT-TRX.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* SPR667 CT07962 6/04  PUT COMP-3 FIELDS UNDER GROUP ITEMS FOR   * REL2.4
000900*                      MID-TIER FUNCTIONALITY                    * REL2.4
000910* PP0810 Z001923 2/08  MODIFIED TO INCLUDE THE ACTION-IND TO BE  * PP0810
000920*                      USED AT THE FRONT END                     * PP0810
      * ENH906 CT07962 11/08 GOALS AND ACHIEVEMENTS                    * ENH906
001000*================================================================*
001200     05  RDW-LENGTH                        PIC S9(04) COMP.
001300     05  FILLER                            PIC X(02).
001400     05  TRX-COMMON-AREA-KEY.
001500         10  COMPANY-CDE                   PIC X(03).
001600         10  POLICY-NUMBER                 PIC X(15).
001700         10  AGENT-NUMBER.
001800             15  AGENT-ID                  PIC X(10).
001900             15  AGENT-PROFILE             PIC X(03).
002000         10  TRX-CODE                      PIC X(04).
002100             88  AGENT-POLICY-COMM-ADJ-TRX VALUE  'CPK '.
002200         10  EFFECTIVE-DATE.
002300             15  EFFECTIVE-YYYY            PIC 9(04).
002400             15  EFFECTIVE-MM              PIC 9(02).
002500             15  EFFECTIVE-DD              PIC 9(02).
002600         10  ONLINE-DATE-TIME-STAMP.
002700             15  DATE-PROCESSED            PIC 9(07) COMP-3.
002800             15  TIME-PROCESSED            PIC 9(07) COMP-3.
002900         10  GROUP-PROCESS-INDICATOR       PIC  X(01).
002910             88  CLIENT-LEVEL              VALUE 'C' 'G'.
002911             88  GROUP-PLAN-LEVEL          VALUE 'G'.
002920             88  POLICY-LEVEL              VALUE 'P'.
002930         10  FILLER                        PIC  X(10).
003000     05  HEADER-INFO.
003100         10  ORIGINATOR-INFO.
003200             15  OPER-ID                   PIC X(04).
003300             15  TERM-ID                   PIC X(04).
003400             15  ORIGINATOR-CODE           PIC X(08).
003500         10  ONLINE-DELETED-REVISED-IND    PIC X(01).
003600             88  DELETED-TRANSACTION       VALUE 'D'.
003700             88  REVISED-TRANSACTION       VALUE 'R'.
003800         10  SORT-CLASS-CODE               PIC 9(01).
003900         10  SORT-SEQUENCE                 PIC 9(03).
004000         10  SORT-DATE.
004100             15  SORT-YYYY                 PIC 9(04).
004200             15  SORT-MM                   PIC 9(02).
004300             15  SORT-DD                   PIC 9(02).
004400         10  FILE-CODE-X.
004410             15  FILE-CODE                 PIC S9(05) COMP-3.
004500         10  PROCESS-DATE.
004600             15  PROCESS-YYYY              PIC 9(04).
004700             15  PROCESS-MM                PIC 9(02).
004800             15  PROCESS-DD                PIC 9(02).
004900         10  SYSTEM-SOURCE-CODE            PIC  X(02).
005000             88  ONLINE-TRX                VALUE 'OL'.
005100             88  VANTAGE-ONE               VALUE 'V1'.
005200             88  UNIVERSAL-LIFE            VALUE 'UL'.
005300         10  REVERSAL-CODE                 PIC X(01).
005400             88  REVERSAL-TRX              VALUE 'R'.
005500         10  REVERSAL-DATE.
005600             15  REVERSAL-YYYY             PIC  9(04).
005700             15  REVERSAL-MM               PIC  9(02).
005800             15  REVERSAL-DD               PIC  9(02).
005900         10  REVERSAL-FILE-CODE-X.
005910             15  REVERSAL-FILE-CODE        PIC S9(5) COMP-3.
006000         10  SOURCE-OF-TRX-CODE            PIC  X.
006100             88  INTERNAL-REVERSAL         VALUE '1'.
006200             88  EXTERNAL-TRX              VALUE '2'.
006300             88  INTERNAL-TRX              VALUE '3'.
006400             88  REAPPLY-TRX               VALUE '4'.
006500             88  REAPPLY-TRX               VALUE '4'.
006600         10  TRX-AMOUNT-X.
006610             15  TRX-AMOUNT                PIC S9(9)V99 COMP-3.
006700         10  ADMIN-SEQUENCE-NO-X.
006710             15  ADMIN-SEQUENCE-NO         PIC S9(11)   COMP-3.
006800         10  COVERAGE-SEQUENCE-NO          PIC XX.
006900         10  EXPLODE-INDICATOR             PIC X.
007000         10  PRODUCT-CODE                  PIC XX.
007010             88  ANNUITY-PRODUCT        VALUE 'A1' 'A2' 'A3'
007020                                              'A4'.
007030             88  ISWL-PRODUCT           VALUE 'I1' 'I2'.
007040             88  TRAD-PRODUCT           VALUE 'T1' 'T2'.
007050             88  UL-PRODUCT             VALUE 'U1' 'U2'.
007060             88  COMMISSION-PRODUCT     VALUE 'C1'.
007070         10  FILLER                        PIC X(5).
007080         10  CLIENT-CONTROL-NUMBER.
007090             15  SYSTEM-DATE.
007091                 20  SYSTEM-YEAR           PIC 9(2).
007092                 20  SYSTEM-MONTH          PIC 9(2).
007093                 20  SYSTEM-DAY            PIC 9(2).
007094             15  HOUR-AND-MINUTE           PIC 9(4).
007095             15  INTERN-EXTERN-IND         PIC X.
007096                 88  EXTERNAL-EXPL-TRX     VALUE 'E'.
007097                 88  INTERNAL-EXPL-TRX     VALUE 'I'.
007098             15  BATCH-CODE                PIC XX.
007099                 88  BASE-SYSTEM-BATCH     VALUE '01' THRU '99'.
007100             15  SEQUENCE-NO               PIC 9(5).
007101         10  CLIENT-ID-NUMBER              PIC X(15).
007102         10  ADMN-POST-NUMBER              PIC X(12).
007103*        10  FILLER                        PIC X(55).              PP0810
007104         10  PPLUS-TRX-COMMON-FETCH-DATA.                          PP0810
007105            15 ORIG-EFFECTIVE-DATE         PIC 9(08).              PP0810
007106            15 RECORD-TYPE                 PIC X(01).              PP0810
007107            15 ACTION-IND                  PIC X(01).              PP0810
007108            15 HISTORY-PROCESS-DATE        PIC 9(08).              PP0810
007109            15 PPLUS-FUTURE-USE            PIC X(37).              PP0810
007110         10  ERROR-AREA.
007200             15  ERROR-CODE                PIC X(04)
007300                        OCCURS 10 TIMES.
007310
007311
007312         10  FUND-NUMBER                   PIC X(03).
007313         10  FILLER                        PIC X(38).
007314
007315
007320     05  BROKER-DEALER-INFO.
007330         10  TRADE-PARTNER-ID-NUM          PIC X(20).
007340         10  CLEARINGHOUSE-NAME            PIC X(30).
007350         10  TRADE-PARTNER-CTL-NUM         PIC X(30).
007360         10  CLEARINGHOUSE-CTL-NUM         PIC X(30).
007370         10  DISTRIB-CUST-ACCT-NUM         PIC X(30).
007380         10  DISTRIB-TRX-ID-NUM            PIC X(30).
007390         10  APPLICATION-CTL-NUM           PIC X(20).
007391         10  FILLER-FUTURE-USE             PIC X(68).
007400     05  TRANSACTION-DATA.
007500         10  STAT-COMPANY-CODE                 PIC  X(03).
007600         10  INSURED-LAST-NAME                 PIC  X(35).
007700         10  PRODUCER-GROUP                    PIC  X(02).
007710         10  WRITING-AGENT-ROLE-CODE           PIC  X(02).
007800         10  WRITING-AGENT-ID                  PIC  X(10).
007900         10  WRITING-AGENT-PROFILE             PIC  X(03).
008000         10  AGENT-NAME                        PIC  X(42).
008100         10  COMM-ADJ-AMT                      PIC  9(09)V99.
008200         10  COMM-ADJ-AMT-ALPHA REDEFINES
008300             COMM-ADJ-AMT                      PIC  X(11).
008400         10  COMM-CATEGORY-IND                 PIC  X(01).
008500             88  VALID-COMM-CATEGORY-IND       VALUE '1'
008600                                                     '2'
008700                                                     '3'.
008800             88  COMM-CATEGORY-1               VALUE '1'.
008900             88  COMM-CATEGORY-2               VALUE '2'.
009000             88  COMM-CATEGORY-3               VALUE '3'.
009100         10  DB-CR-IND                         PIC  X(01).
009200             88  VALID-DB-CR-IND               VALUE ' '
009300                                                     'C'
009400                                                     'D'.
009500             88  DB-OR-CR                      VALUE 'C'
009600                                                     'D'.
009700             88  DB-CR-NOT-APPLICABLE          VALUE ' '.
009800             88  CREDIT-IND                    VALUE 'C'.
009900             88  DEBIT-IND                     VALUE 'D'.
010000         10  ERA-SERVICE-FEE-CODE              PIC  X(01).
010100             88  ADJUST-ERA                    VALUE 'E'.
010300             88  ADJUST-SERVICE-FEES           VALUE 'S'.
010400             88  ADJUST-COMMISSIONS            VALUE ' '.
010500         10  DURATION-IND                      PIC  9(02).
010600             88  VALID-DURATION-IND            VALUE 01 THRU 99.
010700             88  FIRST-YEAR-DURATION           VALUE 01.
010800             88  RENEWAL-YEAR-DURATION         VALUE 02 THRU 99.
010900         10  REASON-CODE-IND                   PIC  X(02).
011000             88  VALID-REASON-CODE-IND         VALUE 'NA'
011100                                                     'MA'
011200                                                     'TB'
011300                                                     'CV'
011400                                                     'AD'.
011500             88  REMITTANCE-TYPE-TRANS         VALUE 'NA'.
011600             88  DUMP-IN-TYPE-TRANS            VALUE 'MA'.
011700             88  CHARGEBACK-TYPE-TRANS         VALUE 'TB'.
011800             88  CONVERSION-TYPE-TRANS         VALUE 'CV'.
011900             88  USER-DEFINED-ADJ-TRANS        VALUE 'AD'.
011910             88  COI-TYPE-TRANS                VALUE 'CI'.
011920             88  ABC-TYPE-TRANS                VALUE 'AB'.
012000         10  JOURNALIZATION-IND                PIC  X(01).
012100             88  VALID-JOURNALIZATION-IND      VALUE 'Y'
012200                                                     'N'.
012300             88  JOURNALIZATION                VALUE 'Y'.
012400             88  BYPASS-JOURNALIZATION         VALUE 'N'.
012500         10  SOURCE-CODE-IND                   PIC  X(02).
012600         10  MEMO-CODE-IND                     PIC  X(02).
012700         10  REPORT-TO-STATEMENT-IND           PIC  X(01).
012800             88  VALID-REPORT-TO-STATEMENT-IND VALUE 'Y'
012900                                                     'N'.
013000             88  REPORT-TO-STATEMENT           VALUE 'Y'.
013100             88  BYPASS-REPORT-TO-STATEMENT    VALUE 'N'.
013200         10  ADJ-EARNINGS-IND                  PIC  X(01).
013300             88  VALID-ADJ-EARNINGS-IND        VALUE 'Y'
013400                                                     'N'.
013500             88  ADJ-EARNINGS                  VALUE 'Y'.
013600             88  BYPASS-ADJ-EARNINGS           VALUE 'N'.
013700         10  ADJ-DESCRIPTION                   PIC  X(40).
013800*        10  FILLER                            PIC X(216).         ENH906
               10  BW-PLAN-ID                        PIC X(8).           ENH906
               10  FILLER                            PIC X(208).         ENH906
