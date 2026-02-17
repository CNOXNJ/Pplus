000100*& DOS 01
000200*01  CONTRACT-SEGMENT.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800*                                                                *
000900*  ENH1.5  KLP  10/02  DATA INTEGRITY                            *
001000* ENH669 CT04962 2/07  ADD TEMPLATE FUNCTIONALITY; PAY FREQUENCY *
001100* ESM061 Z000955 11/04 VESTING AND REVERSION OPTIONS AND RULES   *
001200*                      ENHANCEMENT.                              *
F55964* 55964  CNO3WP  2022  DSS-F CYCLE CONSOLIDATION                 *
001210*================================================================*
001300     05  CONTRACT-SEGMENT-KEY.
001400         10  COMPANY-CODE                 PIC X(03).
001500         10  AGENT-ID                     PIC X(10).
001600         10  SEGMENT-ID                   PIC X(02).
001700             88  CONTRACT-SEGMENT-ID VALUE 'CO'.
001800         10  CONTRACT-TYPE                PIC X(06).
001900         10  TERMINATION-DATE.
002000             15  TERMINATION-YYYY         PIC 9(04).
002100             15  TERMINATION-MM           PIC 9(02).
002200             15  TERMINATION-DD           PIC 9(02).
002210         10  TERMINATION-DATE-R           REDEFINES
002220             TERMINATION-DATE             PIC 9(08).
002300         10  FILLER                       PIC X(16).
002310     05  CO-TEMPLATE-INFORMATION.                                 ENH669
002320         10  TEMPLATE-ID                  PIC X(10).              ENH669
002400     05  LAST-CHANGE-OPERATOR             PIC X(08).
002500     05  LAST-CHANGE-DATE.
002600         10  LAST-CHANGE-YYYY             PIC 9(04).
002700         10  LAST-CHANGE-MM               PIC 9(02).
002800         10  LAST-CHANGE-DD               PIC 9(02).
002810     05  LAST-CHANGE-DATE-R               REDEFINES
002820         LAST-CHANGE-DATE                 PIC 9(08).
002900     05  EFFECTIVE-DATE.
003000         10  EFFECTIVE-YYYY               PIC 9(04).
003100         10  EFFECTIVE-MM                 PIC 9(02).
003200         10  EFFECTIVE-DD                 PIC 9(02).
003210     05  EFFECTIVE-DATE-R                 REDEFINES
003220         EFFECTIVE-DATE                   PIC 9(08).
003300     05  STATUS-CODE                      PIC X(01).
003400         88  ACTIVE-STATUS                VALUE 'A'.
003500         88  REPLACED-STATUS              VALUE 'R'.
F55964*        88  TERMINATED-STATUS            VALUE 'T'.
F55964         88  TERMINATED-STATUS            VALUE 'T' 'V' 'C' 'R'.
003700         88  INACTIVE-STATUS              VALUE 'I'.
F55964         88  VESTED-STATUS                VALUE 'V'.
003800     05  FILLER                           PIC X(02).
003900     05  REPLACEMENT-CONTRACT-TYPE        PIC X(06).
004000     05  COMMISSION-VESTING-CODE          PIC X(01).
004100         88  NO-VESTING                    VALUE 'N'.
F55964*        88  VESTING-ON-POLICY-BASIS       VALUE 'P'.
F55964         88  VESTING-ON-POLICY-BASIS       VALUE 'P'
F55964                                             'B' 'D' 'E'
F55964                                             'F' 'G' 'H'.
F55964*        88  VESTING-ON-CONTRACT-BASIS     VALUE 'C'.
F55964         88  VESTING-ON-CONTRACT-BASIS     VALUE 'C'
F55964                                             'J' 'K' 'O' 'S'.
F55964         88  VESTING-HOLD-CONTRACT-YR      VALUE 'J'.
F55964         88  VESTING-HOLD-CALENDAR-YR      VALUE 'K'.
F55964         88  VESTING-NO-HOLD               VALUE 'O'.
F55964         88  VESTING-SPECIAL               VALUE 'S'.
F55964*        88  VESTING-ALLOWED               VALUE 'P' 'C'.
F55964         88  VESTING-ALLOWED               VALUE 'P' 'C'
F55964                                             'J' 'K' 'O' 'S'
F55964                                             'B' 'D' 'E'
F55964                                             'F' 'G' 'H'.
004500     05  COMMISSION-VESTING-DURATION      PIC 9(02).
004600     05  ABC-QUALIFIER                    PIC X(01).
004700         88  CONTRACT-EFF-DATE-BASED-ABC   VALUE 'C'.
004800         88  POLICY-DURATION-BASED-ABC     VALUE 'P'.
004900         88  NO-ABC-RESTRICTIONS           VALUE 'I'.
005000         88  ABC-PAYABLE                   VALUES 'C' 'P' 'I' .
005100         88  ABC-NOT-PAYABLE               VALUE 'N'.
005200     05  ABC-FACTOR                       PIC 9(02).
005300     05  PREVIOUS-CONTRACT-TYPE           PIC X(06).
005310     05  SERVICE-FEE-VESTING-CODE         PIC X(01).
005320         88  NO-VESTING                    VALUE 'N'.
005330         88  VESTING-ON-POLICY-BASIS       VALUE 'P'.
005340         88  VESTING-ON-CONTRACT-BASIS     VALUE 'C'.
005350         88  VESTING-ALLOWED               VALUE 'P' 'C'.
005360     05  SERVICE-FEE-VESTING-DURATION     PIC 9(02).
005370     05  EXP-ALLOWANCE-VESTING-CODE       PIC X(01).
005380         88  NO-VESTING                    VALUE 'N'.
005390         88  VESTING-ON-POLICY-BASIS       VALUE 'P'.
005391         88  VESTING-ON-CONTRACT-BASIS     VALUE 'C'.
005392         88  VESTING-ALLOWED               VALUE 'P' 'C'.
005393     05  EXP-ALLOWANCE-VESTING-DURATION   PIC 9(02).
005394     05  ABC-VESTING-CODE                 PIC X(01).
005395         88  NO-VESTING                    VALUE 'N'.
005396         88  VESTING-ON-POLICY-BASIS       VALUE 'P'.
005397         88  VESTING-ON-CONTRACT-BASIS     VALUE 'C'.
005398         88  VESTING-ALLOWED               VALUE 'P' 'C'.
005399     05  ABC-VESTING-DURATION             PIC 9(02).
005400     05  TIME-STAMP                       PIC X(26).              ENH1.5
005500     05  TEMPLATE-IND                     PIC X(1).               ENH669
005600*    05  FILLER                           PIC X(401).             ENH1.5
005700*    05  FILLER                           PIC X(375).             ENH1.5
005800     05  VESTING-RULE                     PIC X(01).              ESM061
005900         88 NORMAL-VESTING                 VALUE '1'.             ESM061
006000         88 NO-VESTING                     VALUE '2'.             ESM061
006100         88 PAY-AS-ACTIVE                  VALUE '3'.             ESM061
006200         88 VESTING-OVERRIDES              VALUE '4'.             ESM061
006300     05  DURATION-CALC-RULE               PIC X(01).              ESM061
006400         88 CONTRACT-EFF-DATE              VALUE 'C'.             ESM061
006500         88 PRODUCER-SERVICE-DATE          VALUE 'P'.             ESM061
006600*    05  FILLER                           PIC X(364).             ESM061
006700     05  FILLER                           PIC X(362).             ESM061
006800
