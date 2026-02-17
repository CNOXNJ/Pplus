000100*& DOS 01
000200*01  REPOSITION-TRX.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* PP0810 Z001923 02/08 MODIFIED TO INCLUDE THE ACTION-IND TO BE  * PP0810
000900*                      USED AT THE FRONT END                     * PP0810
001000*================================================================*
001300     05  COMMON-DATA-AREA.
001400         10  RDW-LENGTH                        PIC S9(04) COMP.
001500         10  FILLER                            PIC  X(02).
001600         10  TRX-COMMON-AREA-KEY.
001700             15  COMPANY-CODE                  PIC  X(03).
001800             15  POLICY-NUMBER                 PIC  X(15).
002200             15  AGENT-ID                      PIC  X(10).
002300             15  AGENT-PROFILE                 PIC  X(03).
002400             15  TRX-CODE                      PIC  X(04).
002500                 88  POL-AGENT-CHG-TRX               VALUE 'CPR '.
002600             15  EFFECTIVE-DATE.
002700                 20  EFFECTIVE-YYYY            PIC  9(04).
002800                 20  EFFECTIVE-MM              PIC  9(02).
002900                 20  EFFECTIVE-DD              PIC  9(02).
003000             15  ONLINE-DATE-TIME-STAMP.
003100                 20  DATE-PROCESSED            PIC  9(07) COMP-3.
003200                 20  TIME-PROCESSED            PIC  9(07) COMP-3.
003300             15  GROUP-PROCESS-INDICATOR       PIC  X(01).
003310                 88  CLIENT-LEVEL              VALUE 'C' 'G'.
003311                 88  GROUP-PLAN-LEVEL          VALUE 'G'.
003320                 88  POLICY-LEVEL              VALUE 'P'.
003330             15  FILLER                        PIC  X(10).
003400         10  HEADER-INFO.
003500             15  ORIGINATOR-INFO.
003600                 20  OPER-ID                   PIC  X(04).
003700                 20  TERM-ID                   PIC  X(04).
003800                 20  ORIGINATOR-CODE           PIC  X(08).
003900             15  ONLINE-DELETED-REVISED-IND    PIC  X(01).
004000                 88  DELETED-REVISED-TRX       VALUE 'D' 'R'.
004010                 88  DELETED-TRANSACTION       VALUE 'D'.
004100                 88  REVISED-TRANSACTION       VALUE 'R'.
004200             15  SORT-CLASS-CODE               PIC  9(01).
004300             15  SORT-SEQUENCE                 PIC  9(03).
004400             15  SORT-DATE.
004500                 20  SORT-YYYY                 PIC  9(04).
004600                 20  SORT-MM                   PIC  9(02).
004700                 20  SORT-DD                   PIC  9(02).
004800             15  FILE-CODE                     PIC S9(5) COMP-3.
004900             15  PROCESS-DATE.
005000                 20  PROCESS-YYYY              PIC  9(04).
005100                 20  PROCESS-MM                PIC  9(02).
005200                 20  PROCESS-DD                PIC  9(02).
005300             15  SYSTEM-SOURCE-CODE            PIC  X(02).
005400                 88  ONLINE-TRX                VALUE 'OL'.
005700             15  REVERSAL-CODE                 PIC X(01).
005800                 88  REVERSAL-TRX      VALUE 'R'.
005810             15  REVERSAL-DATE.
005820                 20  REVERSAL-YYYY             PIC  9(04).
005830                 20  REVERSAL-MM               PIC  9(02).
005840                 20  REVERSAL-DD               PIC  9(02).
005850             15  REVERSAL-FILE-CODE            PIC S9(5) COMP-3.
005900             15  SOURCE-OF-TRX-CODE            PIC  X.
006000                 88  INTERNAL-REVERSAL         VALUE '1'.
006100                 88  EXTERNAL-TRX              VALUE '2'.
006200                 88  INTERNAL-TRX              VALUE '3'.
006300                 88  REAPPLY-TRX               VALUE '4'.
006310             15  TRX-AMOUNT                   PIC S9(9)V99 COMP-3.
006320             15  ADMIN-SEQUENCE-NO             PIC S9(11) COMP-3.
006330             15  COVERAGE-SEQUENCE-NO          PIC XX.
006340             15  EXPLODE-INDICATOR             PIC X.
006350             15  PRODUCT-CODE                  PIC XX.
006360                 88  ANNUITY-PRODUCT        VALUE 'A1' 'A2' 'A3'
006370                                                  'A4'.
006380                 88  ISWL-PRODUCT           VALUE 'I1' 'I2'.
006390                 88  TRAD-PRODUCT           VALUE 'T1' 'T2'.
006400                 88  UL-PRODUCT             VALUE 'U1' 'U2'.
006410                 88  COMMISSION-PRODUCT     VALUE 'C1'.
006420             15  FILLER                        PIC X(5).
006440             15  CLIENT-CONTROL-NUMBER.
006450                 20 SYSTEM-DATE.
006460                    25  SYSTEM-YEAR            PIC 9(2).
006470                    25  SYSTEM-MONTH           PIC 9(2).
006480                    25  SYSTEM-DAY             PIC 9(2).
006490                 20 HOUR-AND-MINUTE            PIC 9(4).
006491                 20 INTERN-EXTERN-IND          PIC X.
006492                    88  EXTERNAL-EXPL-TRX      VALUE 'E'.
006493                    88  INTERNAL-EXPL-TRX      VALUE 'I'.
006494                 20 BATCH-CODE                 PIC XX.
006495                    88  BASE-SYSTEM-BATCH    VALUE '01' THRU '99'.
006496                 20  SEQUENCE-NO               PIC 9(5).
006497             15  CLIENT-ID-NUMBER              PIC X(15).
006498             15  ADMN-POST-NUMBER              PIC X(12).
006499*            15  FILLER                        PIC X(55).          PP0810
006500             15  PPLUS-TRX-COMMON-FETCH-DATA.                      PP0810
006501                 20 ORIG-EFFECTIVE-DATE        PIC 9(08).          PP0810
006502                 20 RECORD-TYPE                PIC X(01).          PP0810
006503                 20 ACTION-IND                 PIC X(01).          PP0810
006504                 20 HISTORY-PROCESS-DATE       PIC 9(08).          PP0810
006505                 20 PPLUS-FUTURE-USE           PIC X(37).          PP0810
006510             15  ERROR-AREA.
006600                 20  ERROR-CODE                PIC  X(04)
006700                                               OCCURS 10 TIMES.
006710
006711
006712         10  FUND-NUMBER                       PIC X(03).
006713         10  FILLER                            PIC X(38).
006714
006715
006720     05  BROKER-DEALER-INFO.
006730         10  TRADE-PARTNER-ID-NUM              PIC X(20).
006740         10  CLEARINGHOUSE-NAME                PIC X(30).
006750         10  TRADE-PARTNER-CTL-NUM             PIC X(30).
006760         10  CLEARINGHOUSE-CTL-NUM             PIC X(30).
006770         10  DISTRIB-CUST-ACCT-NUM             PIC X(30).
006780         10  DISTRIB-TRX-ID-NUM                PIC X(30).
006790         10  APPLICATION-CTL-NUM               PIC X(20).
006791         10  FILLER-FUTURE-USE                 PIC X(68).
006800     05  TRANSACTION-INFORMATION.
006810         10  STATUTORY-COMPANY                   PIC X(03).
006811         10  PROCESS-DATE.
006820             15  PROCESS-YYYY                    PIC 9(04).
006830             15  PROCESS-MM                      PIC 9(02).
006840             15  PROCESS-DD                      PIC 9(02).
006900         10  RESTRICT-CODE                       PIC X(01).
007000         10  REASON-MSG                          PIC X(61).
007100         10  FILLER                              PIC X(50).
