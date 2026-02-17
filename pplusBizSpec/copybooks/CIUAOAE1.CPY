000100*& DOS 01
000200*01  AGENT-EARNINGS-SEGMENT.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* P0091     1726 2005  AGENT INFORMATION UPDATE                  * P0091
      * ENH905   2135  2008  ENHANCED LICENSE AND APPOINTMENT          * ENH905
      * MOD051 RMARTI14 6/04 MONTHLY EARNINGS HISTORY                  *
000900*================================================================*
001300     05  AGENT-EARNINGS-KEY.
001400         10  COMPANY-CODE                   PIC X(3).
001500         10  AGENT-ID                       PIC X(10).
001600         10  SEGMENT-ID                     PIC XX.
001700             88  CURRENT-PERIOD             VALUE 'CP'.
001800             88  CURRENT-YTD                VALUE 'CY'.
001900             88  PRIOR-PAY-PERIOD           VALUE 'PP'.
002000             88  PREVIOUS-YTD               VALUE 'PY'.
                   88  COMP-HELD-SEGMENT          VALUE 'VE'.            ENH905
      ****************MOD051*********RMARTI14*******************START** MOD051
                   88  MONTH-END                  VALUE 'ME'.           MOD051
      ****************MOD051*********RMARTI14******************* END ** MOD051
002100         10  PERIOD-END-DATE.
002200             15  PERIOD-END-YYYY            PIC 9(4).
002300             15  PERIOD-END-MM              PIC 9(2).
002400             15  PERIOD-END-DD              PIC 9(2).
002410         10  PERIOD-END-DATE-R              REDEFINES
002420             PERIOD-END-DATE                PIC 9(8).
002500         10  FILLER                         PIC X(22).
002600     05  EARNINGS-ACCUMULATORS.
002700         10  NON-COMMISSION-EARNINGS-X.
002710             15  NON-COMMISSION-EARNINGS    PIC S9(9)V99 COMP-3.
002800         10  SALARY-EARNINGS-X.
002810             15  SALARY-EARNINGS            PIC S9(9)V99 COMP-3.
002900         10  EXPENSE-REIMBURSEMENTS-X.
002910             15  EXPENSE-REIMBURSEMENTS     PIC S9(9)V99 COMP-3.
003100         10  ADVANCE-INTEREST-CHARGES-X.
003110             15  ADVANCE-INTEREST-CHARGES   PIC S9(9)V99 COMP-3.
003200         10  SECONDARY-1-INT-CHARGES-X.
003210             15  SECONDARY-1-INTEREST-CHARGES
003220                                       PIC S9(9)V99 COMP-3.
003300         10  SECONDARY-2-INT-CHARGES-X.
003310             15  SECONDARY-2-INTEREST-CHARGES
003320                                            PIC S9(9)V99 COMP-3.
003400         10  INTEREST-EARNINGS-X.
003410             15  INTEREST-EARNINGS          PIC S9(9)V99 COMP-3.
003500         10  UNRECOGNIZED-INTEREST-X.
003510             15  UNRECOGNIZED-INTEREST      PIC S9(9)V99 COMP-3.
003600         10  MISC-NON-TAXABLE-EARNINGS-X.
003610             15  MISC-NON-TAXABLE-EARNINGS  PIC S9(9)V99 COMP-3.
003700         10  TOTAL-MISC-DEDUCTIONS-X.
003710             15  TOTAL-MISC-DEDUCTIONS      PIC S9(9)V99 COMP-3.
003800         10  TAXABLE-PAYEE-PD-EARNINGS-X.
003810             15  TAXABLE-PAYEE-PAID-EARNINGS
003820                                            PIC S9(9)V99 COMP-3.
003900         10  NONTAXABLE-PAYEE-PD-EARNINGS-X.
003910             15  NONTAXABLE-PAYEE-PAID-EARNINGS
003920                                           PIC S9(9)V99 COMP-3.
003930       07  BUS-ACCUMULATORS.                                       P0091
004000         10  BUSINESS-LEVEL-ACCUMULATORS OCCURS 20 TIMES.
004100             15  BUSINESS-CODE              PIC 99.
004110                 88  ANNUITY-BUSINESS-CODE      VALUES 01 THRU 02.
004120                 88  LIFE-BUSINESS-CODE         VALUES 03 THRU 05.
004200             15  BUSINESS-LEVEL-ACCUMS.
004300                 20  LEVEL-1-FIRST-YEAR-X.
004310                     25  LEVEL-1-FIRST-YEAR
004320                                         PIC S9(9)V99 COMP-3.
004400                 20  OVERWRITE-FIRST-YEAR-X.
004410                     25  OVERWRITE-FIRST-YEAR
004420                                         PIC S9(9)V99 COMP-3.
004500                 20  LEVEL-1-RENEWALS-X.
004510                     25  LEVEL-1-RENEWALS
004520                                         PIC S9(9)V99 COMP-3.
004600                 20  OVERWRITE-RENEWALS-X.
004610                     25  OVERWRITE-RENEWALS
004620                                         PIC S9(9)V99 COMP-3.
004700                 20  TOTAL-ADVANCES-X.
004710                     25  TOTAL-ADVANCES  PIC S9(9)V99 COMP-3.
004800                 20  ADVANCES-OFFSET-BY-EARNINGS-X.
004810                     25  ADVANCES-OFFSET-BY-EARNINGS
004900                                         PIC S9(9)V99 COMP-3.
005000                 20  ADVANCES-OFFSET-BY-RECOUP-X.
005010                     25  ADVANCES-OFFSET-BY-RECOUPMENT
005100                                         PIC S9(9)V99 COMP-3.
005200                 20  ADVANCE-BALANCE-X.
005210                     25  ADVANCE-BALANCE PIC S9(9)V99 COMP-3.
005300                 20  LEVEL-1-ASSET-BASED-COMM-X.
005310                     25  LEVEL-1-ASSET-BASED-COMM
005320                                         PIC S9(9)V99 COMP-3.
005330                 20  OVERWRITE-ASSET-BASED-COMM-X.
005340                     25  OVERWRITE-ASSET-BASED-COMM
005350                                         PIC S9(9)V99 COMP-3.
005400                 20  RETAINED-COMM-BALANCE-X.
005401                     25  RETAINED-COMM-BALANCE
005402                                         PIC S9(9)V99 COMP-3.
005410                 20  LEVEL-1-COST-OF-INSURANCE-X.
005420                     25  LEVEL-1-COST-OF-INSURANCE
005430                                         PIC S9(9)V99 COMP-3.
005431                 20  OVERWRITE-COST-OF-INSURANCE-X.
005432                     25  OVERWRITE-COST-OF-INSURANCE
005433                                         PIC S9(9)V99 COMP-3.
005440                 20  LEVEL-1-SERVICE-FEES-X.
005450                     25  LEVEL-1-SERVICE-FEES
005460                                         PIC S9(9)V99 COMP-3.
005470                 20  OVERWRITE-SERVICE-FEES-X.
005480                     25  OVERWRITE-SERVICE-FEES
005490                                         PIC S9(9)V99 COMP-3.
005491                 20  LEVEL-1-EXPENSE-ALLOWANCES-X.
005492                     25  LEVEL-1-EXPENSE-ALLOWANCES
005493                                         PIC S9(9)V99 COMP-3.
005494                 20  OVERWRITE-EXPENSE-ALLOWANCES-X.
005495                     25  OVERWRITE-EXPENSE-ALLOWANCES
005496                                         PIC S9(9)V99 COMP-3.
005500     05  USER-AREA-1                        PIC X(60).
005600     05  USER-AREA-2                        PIC X(60).
005700     05  FILLER                             PIC X(17).